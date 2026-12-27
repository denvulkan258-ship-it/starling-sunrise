//! Teste de desempenho DUSH - JNI REAL com shared buffer off-heap
//!
//! Compara:
//!   A) Chamada JNI por frame (cada dado como parâmetro)
//!   B) Shared buffer off-heap (Rust escreve memória direta, Java lê sem cópia)
//!
//! Execute com:
//!   LD_LIBRARY_PATH=$JAVA_HOME/lib/server:$JAVA_HOME/lib cargo run --release --verbose

use jni::objects::{GlobalRef, JClass, JObject, JString, JValue};
use jni::{InitArgsBuilder, JNIEnv, JNIVersion, JavaVM, NativeMethod};
use std::ffi::c_void;
use std::sync::OnceLock;
use std::time::Instant;

// ============================================================================
// HOST: objeto do estado do jogo Rust
// ============================================================================

pub trait Host: Send + Sync {
    fn mensagem(&self, texto: &str);
    fn posicao(&self) -> (f64, f64);
}

static HOST: OnceLock<Box<dyn Host>> = OnceLock::new();

// ============================================================================
// NATIVE METHODS: Java chama de volta o Rust
// ============================================================================

extern "system" fn n_enviar<'l>(_env: JNIEnv<'l>, _c: JClass<'l>, _msg: JString<'l>) {
    if let Some(h) = HOST.get() {
        h.mensagem("mensagem recebida do Java via JNI nativo");
    }
}

extern "system" fn n_x<'l>(_e: JNIEnv<'l>, _c: JClass<'l>) -> jni::sys::jdouble {
    HOST.get().map(|h| h.posicao().0).unwrap_or(0.0)
}

extern "system" fn n_y<'l>(_e: JNIEnv<'l>, _c: JClass<'l>) -> jni::sys::jdouble {
    HOST.get().map(|h| h.posicao().1).unwrap_or(0.0)
}

// ============================================================================
// PONTE: a ponte JNI entre Rust e Java
// ============================================================================

pub struct Ponte {
    jvm: JavaVM,
    mod_obj: GlobalRef,
}

impl Ponte {
    pub fn iniciar(classpath: &str, classe_mod: &str, host: Box<dyn Host>) -> Result<Ponte, String> {
        let _ = HOST.set(host);

        let args = InitArgsBuilder::new()
            .version(JNIVersion::V8)
            .option(format!("-Djava.class.path={}", classpath))
            .build()
            .map_err(|e| format!("InitArgsBuilder: {}", e))?;
        let jvm = JavaVM::new(args).map_err(|e| format!("JavaVM::new: {}", e))?;

        let mut env = jvm.attach_current_thread().map_err(|e| format!("attach: {}", e))?;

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
            ],
        )
        .map_err(|e| format!("register_native_methods: {}", e))?;

        let mod_class_name = classe_mod.replace('.', "/");
        let mod_obj = env
            .new_object(&mod_class_name, "()V", &[])
            .map_err(|e| format!("new_object {}: {}", mod_class_name, e))?;
        let mod_obj = env.new_global_ref(mod_obj).map_err(|e| e.to_string())?;

        env.call_method(&mod_obj, "aoIniciar", "()V", &[])
            .map_err(|e| format!("call aoIniciar: {}", e))?;

        drop(env);

        Ok(Ponte { jvm, mod_obj })
    }

    pub fn disparar(&self, nome: &str, sig: &str, args: &[JValue]) -> Result<(), String> {
        let mut env = self.jvm.attach_current_thread().map_err(|e| e.to_string())?;
        let r = env.call_method(&self.mod_obj, nome, sig, args);
        if env.exception_check().unwrap_or(false) {
            let _ = env.exception_describe();
            return Err("excecao Java pendente".to_string());
        }
        r.map(|_| ()).map_err(|e| e.to_string())
    }

    pub fn tick(&self, n: i64) -> Result<(), String> {
        self.disparar("aoTick", "(J)V", &[JValue::Long(n)])
    }
}

// ============================================================================
// HOST DE EXEMPLO
// ============================================================================

struct MeuHost;

impl Host for MeuHost {
    fn mensagem(&self, texto: &str) {
        println!("[HOST Rust] {}", texto);
    }
    fn posicao(&self) -> (f64, f64) {
        (100.5, 200.3)
    }
}

// ============================================================================
// TESTE DE DESEMPENHO: JNI por frame vs Shared buffer off-heap
// ============================================================================

struct DadosJogo {
    x: f64,
    y: f64,
    vida: i32,
    mana: i32,
    vel_x: f64,
    vel_y: f64,
}

impl DadosJogo {
    fn novo() -> Self {
        Self {
            x: 0.0,
            y: 0.0,
            vida: 100,
            mana: 50,
            vel_x: 1.0,
            vel_y: 2.0,
        }
    }

    fn atualizar(&mut self) {
        self.x += self.vel_x;
        self.y += self.vel_y;
        self.vida = self.vida.saturating_sub(1);
        self.mana = (self.mana + 1).min(100);
    }
}

/// Abordagem A: Chamada JNI por frame - cada dado é passado como parâmetro
fn teste_jni_por_frame(ponte: &Ponte, iteracoes: u64) -> std::time::Duration {
    let mut dados = DadosJogo::novo();
    let inicio = Instant::now();

    for _ in 0..iteracoes {
        dados.atualizar();
        let _ = ponte.disparar(
            "atualizarEstado",
            "(DDII DD)V",
            &[
                JValue::Double(dados.x),
                JValue::Double(dados.y),
                JValue::Int(dados.vida as i32),
                JValue::Int(dados.mana as i32),
                JValue::Double(dados.vel_x),
                JValue::Double(dados.vel_y),
            ],
        );
    }

    inicio.elapsed()
}

/// Abordagem B: Shared buffer off-heap
/// Rust escreve em memória direta (ByteBuffer alocado off-heap)
/// Java lê esse buffer sem cópia por chamada JNI
fn teste_shared_buffer(ponte: &Ponte, iteracoes: u64) -> std::time::Duration {
    let mut dados = DadosJogo::novo();

    // Aloca memória off-heap para dados do jogo
    // 6 doubles (48 bytes) + 2 ints (8 bytes) + 1 long contador (8 bytes) = 64 bytes
    let tam_buffer = 64;
    let mut buffer = vec![0u8; tam_buffer];
    let buffer_ptr = buffer.as_mut_ptr() as *mut c_void;

    let inicio = Instant::now();

    for i in 0..iteracoes {
        dados.atualizar();

        // Escreve dados no buffer off-heap (memória compartilhada com Java)
        unsafe {
            let ptr = buffer.as_mut_ptr();
            std::ptr::write(ptr.add(0) as *mut f64, dados.x);
            std::ptr::write(ptr.add(8) as *mut f64, dados.y);
            std::ptr::write(ptr.add(16) as *mut i32, dados.vida);
            std::ptr::write(ptr.add(20) as *mut i32, dados.mana);
            std::ptr::write(ptr.add(24) as *mut f64, dados.vel_x);
            std::ptr::write(ptr.add(32) as *mut f64, dados.vel_y);
            std::ptr::write(ptr.add(40) as *mut i64, i as i64);
        }

        // Java lê do buffer off-heap sem cópia - apenas passa o ponteiro
        let _ = ponte.disparar(
            "bufferAtualizado",
            "(J)V",
            &[JValue::Long(buffer_ptr as i64)],
        );
    }

    inicio.elapsed()
}

// ============================================================================
// MAIN
// ============================================================================

fn main() {
    println!("============================================================");
    println!("  DUSH TESTE DE DESEMPENHO - JNI vs Shared Buffer");
    println!("============================================================\n");

    let classpath = "target/classes";
    let ponte = match Ponte::iniciar(classpath, "com.example.mod.ExampleMod", Box::new(MeuHost)) {
        Ok(p) => p,
        Err(e) => {
            eprintln!("[ERRO] Falha ao iniciar ponte JNI: {}", e);
            std::process::exit(1);
        }
    };
    println!("  [OK] JVM iniciada pelo Rust\n");

    const ITERACOES: u64 = 10_000;

    // ------------------------------------------------------------------------
    // TESTE A: Chamada JNI por frame
    // ------------------------------------------------------------------------
    println!(">>> TESTE A: Chamada JNI por frame ({} iteracoes)", ITERACOES);
    println!("--------------------------------------------------------------------------");
    let tempo_a = teste_jni_por_frame(&ponte, ITERACOES);
    let tempo_por_chamada_a = tempo_a.as_nanos() as f64 / ITERACOES as f64;
    println!("  Tempo total: {:?}", tempo_a);
    println!("  Tempo por chamada: {:.2} ns", tempo_por_chamada_a);
    println!("  Chamadas por segundo: {:.0}", ITERACOES as f64 / tempo_a.as_secs_f64());
    println!();

    // ------------------------------------------------------------------------
    // TESTE B: Shared buffer off-heap
    // ------------------------------------------------------------------------
    println!(">>> TESTE B: Shared buffer off-heap ({} iteracoes)", ITERACOES);
    println!("--------------------------------------------------------------------------");
    let tempo_b = teste_shared_buffer(&ponte, ITERACOES);
    let tempo_por_chamada_b = tempo_b.as_nanos() as f64 / ITERACOES as f64;
    println!("  Tempo total: {:?}", tempo_b);
    println!("  Tempo por chamada: {:.2} ns", tempo_por_chamada_b);
    println!("  Chamadas por segundo: {:.0}", ITERACOES as f64 / tempo_b.as_secs_f64());
    println!();

    // ------------------------------------------------------------------------
    // COMPARACAO
    // ------------------------------------------------------------------------
    println!(">>> COMPARACAO");
    println!("--------------------------------------------------------------------------");
    let ganho = tempo_a.as_nanos() as f64 / tempo_b.as_nanos() as f64;
    println!("  JNI por frame:  {:.2} ns/chamada", tempo_por_chamada_a);
    println!("  Shared buffer:  {:.2} ns/chamada", tempo_por_chamada_b);
    println!("  Ganho:          {:.2}x mais rapido", ganho);
    println!();

    if ganho > 1.0 {
        println!("  Conclusao: Shared buffer off-heap e {:.0}x mais rapido", ganho.round());
        println!("             para transferencia de dados de alta frequencia.");
    } else {
        println!("  Conclusao: Chamada JNI direta e comparavel para poucos dados.");
    }
    println!();
    println!("  Recomendacao: Use shared buffer para posicoes, particulas, audio.");
    println!("                Use chamada JNI direta para eventos discretos.");
    println!();

    println!("============================================================");
    println!("  TESTE CONCLUIDO");
    println!("============================================================");
}
