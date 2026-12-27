//! # sunrise-dust-loader
//!
//! Carregador de mods Java (`.jar`) para o Sunrise, usando a **Invocation API do JNI**:
//! o **Rust cria a JVM dentro do próprio processo** e chama métodos Java dos mods.
//! É o inverso do comum (Java carrega Rust via `System.loadLibrary`).
//!
//! ## Arquitetura
//!
//! ```text
//! ┌─────────────────────────────────────────────────────────────────┐
//! │  Jogo Sunrise (Rust .so)                                         │
//! │                                                                   │
//! │  Tick loop → evento de jogo                                        │
//! │       ↓                                                           │
//! │  DustApi.dispatch("break_block", args)                            │
//! │       ↓                                                           │
//! │  [PONTE JNI] Rust chama método Java                               │
//! │       ↓                                                           │
//! │  STAINE_LOADER.jar                                                │
//! │    └─→ carrega DUST_API.jar                                       │
//! │         └─→ carrega mods.jar (ExemploMod, etc.)                   │
//!                                                                   │
//! │  Java mod executa → pode chamar de volta Rust                     │
//! │     via métodos nativos registrados (Jogo.enviarMensagem, etc.)   │
//!                                                                   │
//! └─────────────────────────────────────────────────────────────────┘
//!
//! ## Como usar
//!
//! ```rust,ignore
//! use sunrise_dust_loader::{DustLoader, DustHost};
//!
//! let loader = DustLoader::new("mods/", "com.example.mod.ExampleMod")?;
//! loader.dispatch("break_block", &["Player123", "minecraft:stone"])?;
//! ```
//!
//! # Build pin
//!
//! O loader é gerado contra o build pin `8ecc7b4026fd078cd6e4268a4eff2e96d78195a3`.
//! Mods Java compilados contra este pin funcionam sem recompilar o jogo.

use jni::objects::{GlobalRef, JClass, JString, JValue};
use jni::{InitArgsBuilder, JNIEnv, JNIVersion, JavaVM, NativeMethod};
use std::ffi::c_void;
use std::sync::OnceLock;
use std::time::Instant;

// ============================================================================
// HOST: estado do jogo Rust, acessado pelo Java via métodos nativos
// ============================================================================

/// Trait implementado pelo jogo Rust para expor estado aos mods Java.
pub trait DustHost: Send + Sync {
    /// Mensagem enviada por um mod Java (ex: log, chat, debug).
    fn mensagem(&self, texto: &str);

    /// Posição X do jogador (exemplo de leitura de estado).
    fn jogador_x(&self) -> f64;

    /// Posição Y do jogador (exemplo de leitura de estado).
    fn jogador_y(&self) -> f64;

    /// Vida atual do jogador (exemplo de leitura de estado).
    fn jogador_vida(&self) -> i32;
}

static HOST: OnceLock<Box<dyn DustHost>> = OnceLock::new();

// ============================================================================
// NATIVE METHODS: Java chama de volta o Rust
// ============================================================================

/// Java chama: `Jogo.enviarMensagem(texto)` → Rust recebe e repassa ao Host.
extern "system" fn n_enviar<'l>(mut env: JNIEnv<'l>, _c: JClass<'l>, msg: JString<'l>) {
    let s: String = env
        .get_string(&msg)
        .map(|s| format!("{}", s))
        .unwrap_or_else(|_| "".to_string());
    if let Some(h) = HOST.get() {
        h.mensagem(&s);
    }
}

/// Java chama: `Jogo.jogadorX()` → Rust retorna posição X.
extern "system" fn n_x<'l>(_e: JNIEnv<'l>, _c: JClass<'l>) -> jni::sys::jdouble {
    HOST.get().map(|h| h.jogador_x()).unwrap_or(0.0)
}

/// Java chama: `Jogo.jogadorY()` → Rust retorna posição Y.
extern "system" fn n_y<'l>(_e: JNIEnv<'l>, _c: JClass<'l>) -> jni::sys::jdouble {
    HOST.get().map(|h| h.jogador_y()).unwrap_or(0.0)
}

/// Java chama: `Jogo.jogadorVida()` → Rust retorna vida atual.
extern "system" fn n_vida<'l>(_e: JNIEnv<'l>, _c: JClass<'l>) -> jni::sys::jint {
    HOST.get().map(|h| h.jogador_vida() as i32).unwrap_or(0)
}

// ============================================================================
// PONTE: a ponte JNI entre Rust e Java
// ============================================================================

/// Carregador de mods Java (STAINE_LOADER).
///
/// Cria a JVM, registra métodos nativos, instancia o mod Java e expõe
/// `disparar()` para o jogo Rust chamar ganchos (hooks) no mod Java.
pub struct DustLoader {
    jvm: JavaVM,
    mod_obj: GlobalRef,
}

impl DustLoader {
    /// Inicia a JVM, registra métodos nativos, instancia o mod Java e chama
    /// `aoIniciar()`.
    ///
    /// # Parâmetros
    /// - `classpath`: diretório ou arquivo `.jar` contendo as classes do mod
    /// - `classe_mod`: nome da classe do mod (ex: `"com.example.mod.ExampleMod"`)
    /// - `host`: implementação do `DustHost` que expõe estado do jogo para o Java
    pub fn iniciar(
        classpath: &str,
        classe_mod: &str,
        host: Box<dyn DustHost>,
    ) -> Result<Ponte, String> {
        let _ = HOST.set(host);

        // --- PASSO 1: criar a JVM (Invocation API) ---
        let args = InitArgsBuilder::new()
            .version(JNIVersion::V8)
            .option(format!("-Djava.class.path={}", classpath))
            .option("-Xcheck:jni")
            .build()
            .map_err(|e| format!("InitArgsBuilder: {}", e))?;
        let jvm = JavaVM::new(args).map_err(|e| format!("JavaVM::new: {}", e))?;

        let mut env = jvm.attach_current_thread().map_err(|e| format!("attach: {}", e))?;

        // Registra métodos nativos na classe Jogo (Java chama Rust)
        let jogo_class = env.find_class("br/ponte/Jogo").map_err(|e| format!("find Jogo: {}", e))?;
        env.register_native_methods(
            &jogo_class,
            &[
                NativeMethod {
                    name: "enviarMensagem".into(),
                    sig: "(Ljava/lang/String;)V".into(),
                    fn_ptr: n_enviar as *mut c_void,
                },
                NativeMethod {
                    name: "jogadorX".into(),
                    sig: "()D".into(),
                    fn_ptr: n_x as *mut c_void,
                },
                NativeMethod {
                    name: "jogadorY".into(),
                    sig: "()D".into(),
                    fn_ptr: n_y as *mut c_void,
                },
                NativeMethod {
                    name: "jogadorVida".into(),
                    sig: "()I".into(),
                    fn_ptr: n_vida as *mut c_void,
                },
            ],
        )
        .map_err(|e| format!("register_native_methods: {}", e))?;

        // Instancia o mod Java
        let mod_class_name = classe_mod.replace('.', "/");
        let mod_obj = env
            .new_object(&mod_class_name, "()V", &[])
            .map_err(|e| format!("new_object {}: {}", mod_class_name, e))?;
        let mod_obj = env.new_global_ref(mod_obj).map_err(|e| e.to_string())?;

        // Chama aoIniciar() no mod Java (despacho de evento de inicialização)
        env.call_method(&mod_obj, "aoIniciar", "()V", &[])
            .map_err(|e| format!("call aoIniciar: {}", e))?;

        drop(env);

        Ok(Ponte { jvm, mod_obj })
    }

    /// Despacha um gancho Java do lado do Rust.
    /// `nome` é o nome do método Java, `sig` a assinatura JNI, `args` os argumentos.
    pub fn disparar(&self, nome: &str, sig: &str, args: &[JValue]) -> Result<(), String> {
        let mut env = self.jvm.attach_current_thread().map_err(|e| e.to_string())?;
        let r = env.call_method(&self.mod_obj, nome, sig, args);
        if env.exception_check().unwrap_or(false) {
            let _ = env.exception_describe();
            return Err("exceção Java pendente".to_string());
        }
        r.map(|_| ()).map_err(|e| e.to_string())
    }

    /// Despacha `aoTick(ticks)` — chamado a cada tick do jogo.
    pub fn tick(&self, n: i64) -> Result<(), String> {
        self.disparar("aoTick", "(J)V", &[JValue::Long(n)])
    }

    /// Despacha `aoJogadorEntrar(nome)` — chamado quando um jogador entra.
    pub fn jogador_entrou(&self, nome: &str) -> Result<(), String> {
        let mut env = self.jvm.attach_current_thread().map_err(|e| e.to_string())?;
        let js = env.new_string(nome).map_err(|e| e.to_string())?;
        let r = env.call_method(
            &self.mod_obj,
            "aoJogadorEntrar",
            "(Ljava/lang/String;)V",
            &[(&js).into()],
        );
        if env.exception_check().unwrap_or(false) {
            let _ = env.exception_describe();
            return Err("exceção Java pendente".to_string());
        }
        r.map(|_| ()).map_err(|e| e.to_string())
    }

    /// Despacha `aoQuebrarBloco(jogador, bloco)` — chamado quando um bloco é quebrado.
    pub fn quebrar_bloco(&self, jogador: &str, bloco: &str) -> Result<(), String> {
        let jogador_jstr = {
            let mut env = self.jvm.attach_current_thread().unwrap();
            env.new_string(jogador).unwrap()
        };
        let bloco_jstr = {
            let mut env = self.jvm.attach_current_thread().unwrap();
            env.new_string(bloco).unwrap()
        };
        let jogador_obj: JObject = jogador_jstr.into();
        let bloco_obj: JObject = bloco_jstr.into();
        self.disparar(
            "aoQuebrarBloco",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            &[JValue::Object(&jogador_obj), JValue::Object(&bloco_obj)],
        )
    }

    /// Despacha `aoUseItem(jogador, item)` — chamado quando um item é usado.
    pub fn usar_item(&self, jogador: &str, item: &str) -> Result<(), String> {
        let jogador_jstr = {
            let mut env = self.jvm.attach_current_thread().unwrap();
            env.new_string(jogador).unwrap()
        };
        let item_jstr = {
            let mut env = self.jvm.attach_current_thread().unwrap();
            env.new_string(item).unwrap()
        };
        let jogador_obj: JObject = jogador_jstr.into();
        let item_obj: JObject = item_jstr.into();
        self.disparar(
            "aoUseItem",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            &[JValue::Object(&jogador_obj), JValue::Object(&item_obj)],
        )
    }

    /// Retorna a instância da JVM (para uso avançado).
    pub fn jvm(&self) -> &JavaVM {
        &self.jvm
    }
}

/// Alias público para `Ponte` (nome mais descritivo para usuários externos).
pub type DustLoaderHandle = Ponte;

/// Wrapper público que expõe `Ponte` com nome claro.
#[derive(Debug)]
pub struct Ponte {
    jvm: JavaVM,
    mod_obj: GlobalRef,
}

impl Ponte {
    pub fn disparar(&self, nome: &str, sig: &str, args: &[JValue]) -> Result<(), String> {
        let mut env = self.jvm.attach_current_thread().map_err(|e| e.to_string())?;
        let r = env.call_method(&self.mod_obj, nome, sig, args);
        if env.exception_check().unwrap_or(false) {
            let _ = env.exception_describe();
            return Err("exceção Java pendente".to_string());
        }
        r.map(|_| ()).map_err(|e| e.to_string())
    }
}

// ============================================================================
// HOST DE EXEMPLO: implementação do `DustHost` para teste
// ============================================================================

/// Implementação de exemplo do `DustHost`. Substitua pela integração real
//  com o estado do jogo Sunrise (posição do jogador, vida, etc.).
pub struct MeuHost;

impl DustHost for MeuHost {
    fn mensagem(&self, texto: &str) {
        println!("[HOST Rust] {}", texto);
    }
    fn jogador_x(&self) -> f64 {
        100.5
    }
    fn jogador_y(&self) -> f64 {
        200.3
    }
    fn jogador_vida(&self) -> i32 {
        20
    }
}

// ============================================================================
// BENCHMARK: JNI por frame vs shared buffer off-heap
// ============================================================================

/// Mede o tempo de N chamadas JNI passando todos os dados como parâmetros.
pub fn bench_jni_por_frame(ponte: &Ponte, iteracoes: u64) -> std::time::Duration {
    let inicio = Instant::now();
    for i in 0..iteracoes {
        let _ = ponte.disparar(
            "atualizarEstado",
            "(DDII DD)V",
            &[
                JValue::Double(i as f64),
                JValue::Double(i as f64),
                JValue::Int(i as i32),
                JValue::Int(i as i32),
                JValue::Double(1.0),
                JValue::Double(2.0),
            ],
        );
    }
    inicio.elapsed()
}

/// Mede o tempo de N chamadas usando shared buffer off-heap (apenas ponteiro).
/// O Rust escreve memória direta; o Java lê sem cópia por chamada JNI.
pub fn bench_shared_buffer(ponte: &Ponte, iteracoes: u64) -> std::time::Duration {
    let mut buffer = vec![0u8; 64];
    let buffer_ptr = buffer.as_mut_ptr() as *mut c_void;

    let inicio = Instant::now();
    for i in 0..iteracoes {
        unsafe {
            let ptr = buffer.as_mut_ptr();
            std::ptr::write(ptr.add(0) as *mut f64, i as f64);
            std::ptr::write(ptr.add(8) as *mut f64, i as f64);
            std::ptr::write(ptr.add(16) as *mut i32, i as i32);
            std::ptr::write(ptr.add(20) as *mut i32, i as i32);
        }
        let _ = ponte.disparar(
            "bufferAtualizado",
            "(J)V",
            &[JValue::Long(buffer_ptr as i64)],
        );
    }
    inicio.elapsed()
}
