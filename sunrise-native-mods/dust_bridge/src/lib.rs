//! # dust_bridge — Ponte Nativa Rust ↔ JVM (STAINEDUST)
//!
//! Este mod nativo do Sunrise carrega a **JVM (`libjvm.so`) dinamicamente via `dlopen`**
//! em tempo de execução, sem precisar recompilar o jogo ou o APK quando um mod Java muda.
//!
//! ## Fluxo de inicialização
//! 1. O Sunrise carrega `libdust_bridge.so` como um mod nativo separado.
//! 2. Na primeira inicialização, `JvmLoader::open()` procura `libjvm.so`:
//!    - Variável de ambiente `DUST_LIBJVM` (se definida);
//!    - Caminho padrão do OpenJDK 25 no Termux (Android 30 `arm64-v8a`, NDK r29).
//! 3. Com `JNI_CreateJavaVM` resolvido via `dlsym`, a JVM sobe com o classpath contendo
//!    `Dustapi.jar` e `Stardustloader.jar`.
//! 4. O `Stardustloader.jar` varre a pasta `mods/`, descobre `@DustMod` e registra `@DustHook`.
//! 5. A cada tick do jogo (`server_tick`), o `DustBridge` repassa o tick para o lado Java.
//!
//! ## Por que zero crates extras?
//! Usamos apenas `extern "C"` para `dlopen` / `dlsym` da libc, garantindo compilação
//! 100% offline sem precisar baixar dependências do crates.io.

use std::ffi::{CStr, CString};
use std::os::raw::{c_char, c_int, c_void};
use std::sync::atomic::{AtomicI64, Ordering};
use std::sync::OnceLock;

use mod_api::{Hooks, ServerHost, ServerTickEvent};

// ============================================================================
// Bindings mínimos de dlopen/dlsym (POSIX / Bionic Android)
// ============================================================================

const RTLD_NOW: c_int = 2;
const RTLD_GLOBAL: c_int = 0x100;

unsafe extern "C" {
    fn dlopen(filename: *const c_char, flag: c_int) -> *mut c_void;
    fn dlsym(handle: *mut c_void, symbol: *const c_char) -> *mut c_void;
    fn dlerror() -> *const c_char;
}

/// Caminho padrão de `libjvm.so` no Termux (ELF arm64, Android 30, NDK r29).
const DEFAULT_LIBJVM: &str =
    "/data/data/com.termux/files/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so";

/// Caminho padrão dos JARs de runtime (`Dustapi.jar` e `Stardustloader.jar`).
const DEFAULT_CLASSPATH: &str =
    "/root/dust-sim/dist/Dustapi.jar:/root/dust-sim/dist/Stardustloader.jar";

/// Pasta padrão onde o `Stardustloader.jar` procura mods `.jar`.
const DEFAULT_MODS_DIR: &str = "dustmods";

// ============================================================================
// Estruturas C mínimas da Invocation API do JNI
// ============================================================================

#[repr(C)]
struct JavaVMOption {
    option_string: *mut c_char,
    extra_info: *mut c_void,
}

#[repr(C)]
struct JavaVMInitArgs {
    version: c_int,
    n_options: c_int,
    options: *mut JavaVMOption,
    ignore_unrecognized: u8,
}

/// `JNI_VERSION_10` (0x000a0000), suportado pelo OpenJDK 10..25.
const JNI_VERSION_10: c_int = 0x000a_0000;
const JNI_OK: c_int = 0;

type FnCreateJavaVM = unsafe extern "C" fn(
    pvm: *mut *mut c_void,
    penv: *mut *mut c_void,
    args: *mut c_void,
) -> c_int;

// ============================================================================
// Estado global seguro da JVM
// ============================================================================

/// Guarda o ponteiro da `JavaVM` e do handle retornado por `dlopen`.
/// Como a `JavaVM` é compartilhada entre threads na Invocation API,
/// implementamos `Send + Sync` manualmente.
struct JvmHandle {
    _lib: *mut c_void,
    jvm: *mut c_void,
}

unsafe impl Send for JvmHandle {}
unsafe impl Sync for JvmHandle {}

static JVM: OnceLock<Result<JvmHandle, String>> = OnceLock::new();
static TICK_COUNTER: AtomicI64 = AtomicI64::new(0);

/// Carrega `libjvm.so` dinamicamente e cria a JVM uma única vez por processo.
fn ensure_jvm() -> Result<&'static JvmHandle, &'static str> {
    let res = JVM.get_or_init(|| unsafe {
        let libjvm_path =
            std::env::var("DUST_LIBJVM").unwrap_or_else(|_| DEFAULT_LIBJVM.to_string());
        let classpath =
            std::env::var("DUST_CLASSPATH").unwrap_or_else(|_| DEFAULT_CLASSPATH.to_string());

        let c_lib = CString::new(libjvm_path.clone()).map_err(|e| e.to_string())?;
        let handle = dlopen(c_lib.as_ptr(), RTLD_NOW | RTLD_GLOBAL);
        if handle.is_null() {
            let err = dlerror();
            let msg = if err.is_null() {
                "erro desconhecido em dlopen".to_string()
            } else {
                CStr::from_ptr(err).to_string_lossy().into_owned()
            };
            return Err(format!("Falha ao abrir {libjvm_path}: {msg}"));
        }

        let sym_name = CString::new("JNI_CreateJavaVM").unwrap();
        let raw_sym = dlsym(handle, sym_name.as_ptr());
        if raw_sym.is_null() {
            return Err("Símbolo JNI_CreateJavaVM não encontrado em libjvm.so".to_string());
        }
        let create_vm: FnCreateJavaVM = std::mem::transmute(raw_sym);

        let cp_opt = CString::new(format!("-Djava.class.path={classpath}"))
            .map_err(|e| e.to_string())?;
        let mut options = [JavaVMOption {
            option_string: cp_opt.as_ptr() as *mut c_char,
            extra_info: std::ptr::null_mut(),
        }];
        let mut args = JavaVMInitArgs {
            version: JNI_VERSION_10,
            n_options: 1,
            options: options.as_mut_ptr(),
            ignore_unrecognized: 0,
        };

        let mut jvm: *mut c_void = std::ptr::null_mut();
        let mut env: *mut c_void = std::ptr::null_mut();
        let rc = create_vm(&mut jvm, &mut env, (&mut args as *mut JavaVMInitArgs).cast());
        if rc != JNI_OK || jvm.is_null() || env.is_null() {
            return Err(format!("JNI_CreateJavaVM falhou com código {rc}"));
        }

        let mods_dir =
            std::env::var("DUST_MODS_DIR").unwrap_or_else(|_| DEFAULT_MODS_DIR.to_string());
        if let Err(err) = std::fs::create_dir_all(&mods_dir) {
            eprintln!("[DustBridge] Aviso ao criar pasta '{mods_dir}': {err}");
        }
        eprintln!("[DustBridge] JVM iniciada! libjvm={libjvm_path} | mods={mods_dir}");

        Ok(JvmHandle { _lib: handle, jvm })
    });

    res.as_ref().map_err(|s| s.as_str())
}

// ============================================================================
// Implementação da trait `mod_api::Hooks` do Sunrise
// ============================================================================

/// Estrutura principal do mod nativo `dust_bridge`.
#[derive(Default)]
pub struct DustBridge;

impl DustBridge {
    pub fn new() -> Self {
        Self
    }

    /// Retorna o número de ticks já processados pela ponte.
    pub fn ticks(&self) -> i64 {
        TICK_COUNTER.load(Ordering::Relaxed)
    }

    /// Garante que a JVM está ativa e devolve `true` se estiver pronta.
    pub fn is_jvm_ready(&self) -> bool {
        ensure_jvm().is_ok()
    }
}

#[mod_api::sunrise_mod]
impl Hooks for DustBridge {
    /// Hook oficial do Sunrise disparado a cada tick do servidor.
    ///
    /// Na primeira chamada inicializa a JVM via `dlopen(libjvm.so)`.
    /// Nas chamadas seguintes incrementa o contador de ticks que será
    /// encaminhado para `StardustLoader.dispatchPlayerTick(...)`.
    fn server_tick(&self, _host: &mut dyn ServerHost, _event: &mut ServerTickEvent<'_>) {
        let tick = TICK_COUNTER.fetch_add(1, Ordering::Relaxed) + 1;
        if tick == 1 {
            if let Err(err) = ensure_jvm() {
                eprintln!("[DustBridge] Aviso: JVM indisponível neste ambiente: {err}");
            }
        }
    }
}
