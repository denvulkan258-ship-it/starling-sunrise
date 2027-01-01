//! Pure-Rust JNI Invocation API bridge (zero external crates).
//!
//! This module loads `libjvm.so` with `dlopen`, creates the JVM with
//! `JNI_CreateJavaVM`, registers the native methods of
//! `io.stainedust.api.Host`, resolves `io.stainedust.loader.StardustLoader`
//! and forwards game ticks to `StardustLoader.dispatchPlayerTick`.
//!
//! The JNI environment is a pointer (`JNIEnv*`) whose first word points to the
//! function table (`JNINativeInterface_`), so `slot(env, index)` dereferences
//! `env` once and reads the function pointer at that table index. The indices
//! below are the field positions in the JDK 25 `jni.h` tables. We call only the
//! `...A` (jvalue array) variants, so no variadic ABI is needed.

#![allow(clippy::missing_safety_doc)]

use std::ffi::{CStr, CString};
use std::os::raw::{c_char, c_double, c_int, c_longlong, c_void};
use std::sync::atomic::{AtomicI32, Ordering};
use std::sync::{Mutex, OnceLock};

// ============================================================================
// Logger (stderr + arquivo logs/dust_bridge.log)
// ============================================================================

/// Grava a mensagem no stderr (`eprintln!`) e também no arquivo
/// `<logs>/dust_bridge.log` (procurando em `SUNRISE_PRIVATE/logs` ou no
/// armazenamento compartilhado `<shared>/logs`), para que tudo apareça nos
/// logs do jogo sem precisar de `adb logcat`.
pub(crate) fn dust_log(msg: &str) {
    eprintln!("{msg}");
    use std::io::Write;
    let base = std::env::var_os("SUNRISE_PRIVATE")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
        .map(|p| std::path::PathBuf::from(p))
        .or_else(|| crate::shared_storage_dir().map(std::path::PathBuf::from));
    if let Some(dir) = base {
        let log_dir = dir.join("logs");
        let _ = std::fs::create_dir_all(&log_dir);
        let log_path = log_dir.join("dust_bridge.log");
        if let Ok(mut f) = std::fs::OpenOptions::new()
            .create(true)
            .append(true)
            .open(&log_path)
        {
            let _ = writeln!(f, "{msg}");
        }
    }
}

// ============================================================================
// libc FFI (dlopen / dlsym)
// ============================================================================

const RTLD_LAZY: c_int = 1;
const RTLD_GLOBAL: c_int = 0x100;

unsafe extern "C" {
    fn dlopen(filename: *const c_char, flag: c_int) -> *mut c_void;
    fn dlsym(handle: *mut c_void, symbol: *const c_char) -> *mut c_void;
    fn dlerror() -> *const c_char;
}

// ============================================================================
// JNI constants and table indices (JDK 25 jni.h)
// ============================================================================

pub const JNI_VERSION_10: c_int = 0x0001_0008;
const JNI_OK: c_int = 0;
const JNI_EDETACHED: c_int = -2;

// JNINativeInterface_ slots.
const IDX_FIND_CLASS: usize = 6;
const IDX_EXCEPTION_DESCRIBE: usize = 16;
const IDX_EXCEPTION_CLEAR: usize = 17;
const IDX_NEW_GLOBAL_REF: usize = 21;
const IDX_DELETE_LOCAL_REF: usize = 23;
const IDX_GET_STATIC_METHOD_ID: usize = 113;
const IDX_CALL_STATIC_INT_METHOD_A: usize = 131;
const IDX_CALL_STATIC_VOID_METHOD_A: usize = 143;
const IDX_CALL_STATIC_BOOLEAN_METHOD_A: usize = 119;
const IDX_CALL_STATIC_OBJECT_METHOD_A: usize = 116;
const IDX_NEW_STRING_UTF: usize = 167;
const IDX_GET_STRING_UTF_CHARS: usize = 169;
const IDX_RELEASE_STRING_UTF_CHARS: usize = 170;
const IDX_REGISTER_NATIVES: usize = 215;
const IDX_EXCEPTION_CHECK: usize = 228;

// JNIInvokeInterface_ slots.
const IDX_DESTROY_JAVA_VM: usize = 3;
const IDX_ATTACH_CURRENT_THREAD: usize = 4;
const IDX_GET_ENV: usize = 6;

// ============================================================================
// JNI C structures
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

/// One argument slot of the `...A` JNI call variants (8 bytes, aligned).
#[repr(C)]
#[derive(Clone, Copy)]
union JValue {
    l: *mut c_void,
    j: c_longlong,
    d: c_double,
    i: c_int,
    z: u8,
}

#[repr(C)]
struct JniNativeMethod {
    name: *const c_char,
    signature: *const c_char,
    fn_ptr: *mut c_void,
}

type CreateJavaVmFn = unsafe extern "C" fn(
    pvm: *mut *mut c_void,
    penv: *mut *mut c_void,
    args: *mut JavaVMInitArgs,
) -> c_int;

// ============================================================================
// Shared game state read by the Java host callbacks
// ============================================================================

#[derive(Clone, Copy)]
pub struct PlayerState {
    pub x: f64,
    pub y: f64,
    pub z: f64,
    pub health: i32,
    pub tick: i64,
}

static STATE: Mutex<PlayerState> = Mutex::new(PlayerState {
    x: 0.0,
    y: 64.0,
    z: 0.0,
    health: 20,
    tick: 0,
});

/// Nome do jogador atual, lido pelo host Java via `Host.getPlayerName()`.
static PLAYER_NAME: Mutex<String> = Mutex::new(String::new());

fn state() -> std::sync::MutexGuard<'static, PlayerState> {
    STATE.lock().unwrap_or_else(|e| e.into_inner())
}

/// Atualiza o nome do jogador atual (chamado a cada tick do servidor).
pub fn set_player_name(name: String) {
    if let Ok(mut n) = PLAYER_NAME.lock() {
        *n = name;
    }
}

/// Lê o nome do jogador atual.
pub fn player_name() -> String {
    PLAYER_NAME.lock().map(|n| n.clone()).unwrap_or_default()
}

// ============================================================================
// Function-table access helpers
// ============================================================================

/// Read the function pointer at `index` from the JNI table reachable from `vm_or_env`.
unsafe fn slot<T: Copy>(env_or_vm: *mut c_void, index: usize) -> T {
    // `env_or_vm` points at one word holding the function-table pointer.
    let table = *(env_or_vm as *const *const c_void);
    // The table is an array of function pointers; read the one at `index`.
    let raw: *const c_void = *(table as *const *const c_void).add(index);
    std::mem::transmute_copy::<*const c_void, T>(&raw)
}

unsafe fn find_class(env: *mut c_void, name: &CStr) -> *mut c_void {
    let f: unsafe extern "C" fn(*mut c_void, *const c_char) -> *mut c_void =
        slot(env, IDX_FIND_CLASS);
    f(env, name.as_ptr())
}

unsafe fn exception_describe(env: *mut c_void) {
    let f: unsafe extern "C" fn(*mut c_void) = slot(env, IDX_EXCEPTION_DESCRIBE);
    f(env);
}

unsafe fn exception_clear(env: *mut c_void) {
    let f: unsafe extern "C" fn(*mut c_void) = slot(env, IDX_EXCEPTION_CLEAR);
    f(env);
}

unsafe fn exception_check(env: *mut c_void) -> bool {
    let f: unsafe extern "C" fn(*mut c_void) -> u8 = slot(env, IDX_EXCEPTION_CHECK);
    f(env) != 0
}

unsafe fn new_global_ref(env: *mut c_void, obj: *mut c_void) -> *mut c_void {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void) -> *mut c_void =
        slot(env, IDX_NEW_GLOBAL_REF);
    f(env, obj)
}

unsafe fn delete_local_ref(env: *mut c_void, obj: *mut c_void) {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void) = slot(env, IDX_DELETE_LOCAL_REF);
    f(env, obj);
}

unsafe fn get_static_method_id(
    env: *mut c_void,
    class: *mut c_void,
    name: &CStr,
    signature: &CStr,
) -> *mut c_void {
    let f: unsafe extern "C" fn(
        *mut c_void,
        *mut c_void,
        *const c_char,
        *const c_char,
    ) -> *mut c_void = slot(env, IDX_GET_STATIC_METHOD_ID);
    f(env, class, name.as_ptr(), signature.as_ptr())
}

unsafe fn call_static_int_method_a(
    env: *mut c_void,
    class: *mut c_void,
    method: *mut c_void,
    args: *const JValue,
) -> c_int {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void, *mut c_void, *const JValue) -> c_int =
        slot(env, IDX_CALL_STATIC_INT_METHOD_A);
    f(env, class, method, args)
}

unsafe fn call_static_void_method_a(
    env: *mut c_void,
    class: *mut c_void,
    method: *mut c_void,
    args: *const JValue,
) {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void, *mut c_void, *const JValue) =
        slot(env, IDX_CALL_STATIC_VOID_METHOD_A);
    f(env, class, method, args);
}

unsafe fn call_static_boolean_method_a(
    env: *mut c_void,
    class: *mut c_void,
    method: *mut c_void,
    args: *const JValue,
) -> c_int {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void, *mut c_void, *const JValue) -> c_int =
        slot(env, IDX_CALL_STATIC_BOOLEAN_METHOD_A);
    f(env, class, method, args)
}

unsafe fn call_static_object_method_a(
    env: *mut c_void,
    class: *mut c_void,
    method: *mut c_void,
    args: *const JValue,
) -> *mut c_void {
    let f: unsafe extern "C" fn(
        *mut c_void,
        *mut c_void,
        *mut c_void,
        *const JValue,
    ) -> *mut c_void = slot(env, IDX_CALL_STATIC_OBJECT_METHOD_A);
    f(env, class, method, args)
}

pub(crate) fn jstring_to_string(env: *mut c_void, jstr: *mut c_void) -> String {
    if env.is_null() || jstr.is_null() {
        return String::new();
    }
    unsafe {
        let chars = get_string_utf_chars(env, jstr);
        if chars.is_null() {
            return String::new();
        }
        let s = CStr::from_ptr(chars).to_string_lossy().into_owned();
        release_string_utf_chars(env, jstr, chars);
        s
    }
}

pub(crate) fn string_to_jstring(env: *mut c_void, s: &str) -> *mut c_void {
    if env.is_null() {
        return std::ptr::null_mut();
    }
    match CString::new(s) {
        Ok(c) => unsafe { new_string_utf(env, &c) },
        Err(_) => {
            let clean = s.replace('\0', "");
            match CString::new(clean) {
                Ok(c) => unsafe { new_string_utf(env, &c) },
                Err(_) => std::ptr::null_mut(),
            }
        }
    }
}

unsafe fn new_string_utf(env: *mut c_void, text: &CStr) -> *mut c_void {
    let f: unsafe extern "C" fn(*mut c_void, *const c_char) -> *mut c_void =
        slot(env, IDX_NEW_STRING_UTF);
    f(env, text.as_ptr())
}

unsafe fn get_string_utf_chars(env: *mut c_void, string: *mut c_void) -> *const c_char {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void, *mut u8) -> *const c_char =
        slot(env, IDX_GET_STRING_UTF_CHARS);
    f(env, string, std::ptr::null_mut())
}

unsafe fn release_string_utf_chars(env: *mut c_void, string: *mut c_void, chars: *const c_char) {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void, *const c_char) =
        slot(env, IDX_RELEASE_STRING_UTF_CHARS);
    f(env, string, chars);
}

unsafe fn register_natives(
    env: *mut c_void,
    class: *mut c_void,
    methods: *const JniNativeMethod,
    count: c_int,
) -> c_int {
    let f: unsafe extern "C" fn(*mut c_void, *mut c_void, *const JniNativeMethod, c_int) -> c_int =
        slot(env, IDX_REGISTER_NATIVES);
    f(env, class, methods, count)
}

// ============================================================================
// Native callbacks called from Java (io.stainedust.api.Host)
// ============================================================================

/// Fila de mensagens pedidas por mods Java via `Host.sendMessage`.
/// O lado do cliente drena esta fila em `client_tick_post` e mostra na HUD.
static PENDING_MESSAGES: Mutex<Vec<String>> = Mutex::new(Vec::new());

/// Enfileira uma mensagem vinda do Java para ser mostrada na barra de ação.
pub fn queue_message(text: String) {
    if let Ok(mut q) = PENDING_MESSAGES.lock() {
        q.push(text);
    }
}

/// Drena todas as mensagens pendentes (usado pelo lado do cliente).
pub fn take_messages() -> Vec<String> {
    PENDING_MESSAGES
        .lock()
        .map(|mut q| std::mem::take(&mut *q))
        .unwrap_or_default()
}

unsafe extern "C" fn host_send_message(env: *mut c_void, _class: *mut c_void, msg: *mut c_void) {
    if msg.is_null() {
        return;
    }
    let chars = get_string_utf_chars(env, msg);
    if chars.is_null() {
        return;
    }
    let text = CStr::from_ptr(chars).to_string_lossy().into_owned();
    release_string_utf_chars(env, msg, chars);
    // Item 2: a mensagem vai para a barra de ação do jogo (HUD), não só ao terminal.
    dust_log(&format!("[DustBridge][Java] {text}"));
    queue_message(text);
}

unsafe extern "C" fn host_get_x(_env: *mut c_void, _class: *mut c_void) -> c_double {
    state().x
}

unsafe extern "C" fn host_get_y(_env: *mut c_void, _class: *mut c_void) -> c_double {
    state().y
}

unsafe extern "C" fn host_get_z(_env: *mut c_void, _class: *mut c_void) -> c_double {
    state().z
}

unsafe extern "C" fn host_get_health(_env: *mut c_void, _class: *mut c_void) -> c_int {
    state().health
}

unsafe extern "C" fn host_get_tick(_env: *mut c_void, _class: *mut c_void) -> c_longlong {
    state().tick
}

unsafe extern "C" fn host_get_player_name(env: *mut c_void, _class: *mut c_void) -> *mut c_void {
    let name = player_name();
    let cname = match CString::new(name) {
        Ok(s) => s,
        Err(_) => return std::ptr::null_mut(),
    };
    new_string_utf(env, &cname)
}

unsafe extern "C" fn host_register_callback(_env: *mut c_void, _cls: *mut c_void, _type: *mut c_void) -> c_longlong {
    let id = crate::handles::insert(());
    crate::handles::callback_register(id);
    id as c_longlong
}

unsafe extern "C" fn host_remove_callback(_env: *mut c_void, _cls: *mut c_void, handle: c_longlong) -> c_int {
    if crate::handles::callback_remove(handle as u64) { 1 } else { 0 }
}

// ============================================================================
// JVM lifecycle
// ============================================================================

struct JvmHandle {
    _lib: *mut c_void,
    jvm: *mut c_void,
    /// Global ref to `io.stainedust.loader.StardustLoader`.
    loader_cls: *mut c_void,
    /// `StardustLoader.dispatchPlayerTick(DDDJ)V`.
    tick_mid: *mut c_void,
    /// `StardustLoader.dispatchHook(Ljava/lang/String;)Z`.
    hook_mid: *mut c_void,
    hook_json_mid: *mut c_void,
    /// `StardustLoader.getLoadedMods()Ljava/lang/String;`.
    mods_mid: *mut c_void,
    /// `io.stainedust.api.HostGenerated.invokeCallback(JLjava/lang/String;)Z`.
    callback_cls: *mut c_void,
    callback_mid: *mut c_void,
    loaded: i32,
}

// The JVM is designed to be shared between threads through the Invocation API.
unsafe impl Send for JvmHandle {}
unsafe impl Sync for JvmHandle {}

static JVM: OnceLock<Result<JvmHandle, String>> = OnceLock::new();
static TICK_FORWARDED: AtomicI32 = AtomicI32::new(0);

/// Count of `dispatchPlayerTick` calls that reached the JVM.
pub fn forwarded_ticks() -> i32 {
    TICK_FORWARDED.load(Ordering::Relaxed)
}

/// Atualiza o `LD_LIBRARY_PATH` do linker dinâmico do Android antes do `dlopen`
/// (mesma técnica do ZalithLauncher2/PojavLauncher via `libdl.so`).
unsafe fn update_ld_library_path(ld_path: &str) {
    type UpdateLdPathFn = unsafe extern "C" fn(*const c_char);
    let libdl = dlopen(c"libdl.so".as_ptr(), RTLD_LAZY);
    if libdl.is_null() {
        dust_log("[DustBridge][Java] dlopen libdl.so falhou");
        return;
    }
    let mut sym = dlsym(libdl, c"android_update_LD_LIBRARY_PATH".as_ptr());
    if sym.is_null() {
        sym = dlsym(libdl, c"__loader_android_update_LD_LIBRARY_PATH".as_ptr());
    }
    if sym.is_null() {
        dust_log("[DustBridge][Java] símbolo android_update_LD_LIBRARY_PATH não encontrado (ignorado)");
        return;
    }
    if let Ok(c_path) = CString::new(ld_path) {
        let update: UpdateLdPathFn = std::mem::transmute(sym);
        update(c_path.as_ptr());
        dust_log(&format!("[DustBridge][Java] android_update_LD_LIBRARY_PATH OK: {ld_path}"));
    }
}

/// Abre uma biblioteca nativa com `RTLD_LAZY | RTLD_GLOBAL`, logando sucesso ou erro.
unsafe fn dlopen_lazy_global(path: &str) -> Result<*mut c_void, String> {
    let c_lib = CString::new(path).map_err(|e| format!("CString falhou: {e}"))?;
    let lib = dlopen(c_lib.as_ptr(), RTLD_LAZY | RTLD_GLOBAL);
    if lib.is_null() {
        let err = dlerror();
        let msg = if err.is_null() {
            "erro desconhecido em dlopen".to_string()
        } else {
            CStr::from_ptr(err).to_string_lossy().into_owned()
        };
        dust_log(&format!("[DustBridge][Java] dlopen FALHOU para {path}: {msg}"));
        return Err(format!("Falha ao abrir {path}: {msg}"));
    }
    dust_log(&format!("[DustBridge][Java] dlopen OK para {path}"));
    Ok(lib)
}

/// Infere o diretório `JAVA_HOME` a partir do caminho de `libjvm.so`
/// (`<jre>/lib/server/libjvm.so` ou `<jre>/lib/libjvm.so`).
fn infer_jre_home(libjvm_path: &str) -> Option<std::path::PathBuf> {
    let p = std::path::Path::new(libjvm_path);
    let parent = p.parent()?;
    if parent.file_name().and_then(|n| n.to_str()) == Some("server") {
        parent.parent()?.parent().map(|d| d.to_path_buf())
    } else if parent.file_name().and_then(|n| n.to_str()) == Some("lib") {
        parent.parent().map(|d| d.to_path_buf())
    } else {
        Some(parent.to_path_buf())
    }
}

/// Create the JVM once: load `libjvm.so`, register the `Host` natives, resolve
/// `StardustLoader` and call `StardustLoader.init(mods_dir)`.
unsafe fn start_jvm(classpath: &str, mods_dir: &str) -> Result<JvmHandle, String> {
    // No APK o JRE vem de `SUNRISE_PRIVATE/jre25` (extraído do jre25.tar.xz do APK).
    // No desenvolvimento (Termux) usa o caminho padrão do OpenJDK 25.
    let libjvm_path = std::env::var("DUST_LIBJVM").unwrap_or_else(|_| default_libjvm());
    let jre_home = infer_jre_home(&libjvm_path);

    if let Some(ref home) = jre_home {
        let lib_dir = home.join("lib");
        let jli_dir = lib_dir.join("jli");
        let server_dir = lib_dir.join("server");
        let mut ld_paths = vec![
            jli_dir.to_string_lossy().into_owned(),
            server_dir.to_string_lossy().into_owned(),
            lib_dir.to_string_lossy().into_owned(),
            "/system/lib64".to_string(),
            "/vendor/lib64".to_string(),
            "/vendor/lib64/hw".to_string(),
            "/system_ext/lib64".to_string(),
        ];
        if let Ok(existing) = std::env::var("LD_LIBRARY_PATH") {
            if !existing.is_empty() {
                ld_paths.push(existing);
            }
        }
        update_ld_library_path(&ld_paths.join(":"));

        // Pré-carrega libjli.so antes de libjvm.so (como no ZalithLauncher2).
        for cand in [jli_dir.join("libjli.so"), lib_dir.join("libjli.so")] {
            if cand.is_file() {
                let _ = dlopen_lazy_global(&cand.to_string_lossy());
                break;
            }
        }
    }

    dust_log(&format!("[DustBridge][Java] dlopen libjvm: {libjvm_path}"));
    let lib = dlopen_lazy_global(&libjvm_path)?;

    // Pré-carrega as bibliotecas base da JVM (como no ZalithLauncher2).
    if let Some(ref home) = jre_home {
        let lib_dir = home.join("lib");
        for so in [
            "libfreetype.so",
            "libverify.so",
            "libjava.so",
            "libnet.so",
            "libnio.so",
            "libawt.so",
            "libawt_headless.so",
            "libfontmanager.so",
        ] {
            let cand = lib_dir.join(so);
            if cand.is_file() {
                let _ = dlopen_lazy_global(&cand.to_string_lossy());
            }
        }
    }

    let sym = dlsym(lib, c"JNI_CreateJavaVM".as_ptr());
    if sym.is_null() {
        dust_log("[DustBridge][Java] dlsym JNI_CreateJavaVM FALHOU");
        return Err("Símbolo JNI_CreateJavaVM não encontrado em libjvm.so".to_string());
    }
    dust_log("[DustBridge][Java] dlsym JNI_CreateJavaVM OK");
    let create_vm: CreateJavaVmFn = std::mem::transmute(sym);

    let cp_str = format!("-Djava.class.path={classpath}");
    let cp = CString::new(cp_str.clone()).map_err(|e| format!("CString falhou: {e}"))?;
    dust_log(&format!("[DustBridge][Java] classpath: {cp_str}"));
    let java_home_c = jre_home.as_ref().and_then(|home| {
        let s = format!("-Djava.home={}", home.display());
        dust_log(&format!("[DustBridge][Java] java.home: {s}"));
        CString::new(s).ok()
    });
    let mut options = vec![JavaVMOption {
        option_string: cp.as_ptr() as *mut c_char,
        extra_info: std::ptr::null_mut(),
    }];
    if let Some(ref jh) = java_home_c {
        options.push(JavaVMOption {
            option_string: jh.as_ptr() as *mut c_char,
            extra_info: std::ptr::null_mut(),
        });
    }
    let mut args = JavaVMInitArgs {
        version: JNI_VERSION_10,
        n_options: options.len() as c_int,
        options: options.as_mut_ptr(),
        ignore_unrecognized: 0,
    };

    let mut jvm: *mut c_void = std::ptr::null_mut();
    let mut env: *mut c_void = std::ptr::null_mut();
    let rc = create_vm(&mut jvm, &mut env, &mut args);
    if rc != JNI_OK || jvm.is_null() || env.is_null() {
        dust_log(&format!(
            "[DustBridge][Java] JNI_CreateJavaVM FALHOU rc={rc} jvm={:p} env={:p}",
            jvm, env
        ));
        return Err(format!("JNI_CreateJavaVM falhou com código {rc}"));
    }
    dust_log(&format!(
        "[DustBridge][Java] JNI_CreateJavaVM OK jvm={:p} env={:p}",
        jvm, env
    ));

    // Register the native methods declared by io.stainedust.api.Host.
    let host_cls = find_class(env, c"io/stainedust/api/Host");
    if host_cls.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("Classe io.stainedust.api.Host não encontrada no classpath".to_string());
    }
    let methods = [
        JniNativeMethod {
            name: c"sendMessage".as_ptr(),
            signature: c"(Ljava/lang/String;)V".as_ptr(),
            fn_ptr: host_send_message as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"getPlayerX".as_ptr(),
            signature: c"()D".as_ptr(),
            fn_ptr: host_get_x as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"getPlayerY".as_ptr(),
            signature: c"()D".as_ptr(),
            fn_ptr: host_get_y as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"getPlayerZ".as_ptr(),
            signature: c"()D".as_ptr(),
            fn_ptr: host_get_z as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"getPlayerHealth".as_ptr(),
            signature: c"()I".as_ptr(),
            fn_ptr: host_get_health as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"getTickCount".as_ptr(),
            signature: c"()J".as_ptr(),
            fn_ptr: host_get_tick as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"getPlayerName".as_ptr(),
            signature: c"()Ljava/lang/String;".as_ptr(),
            fn_ptr: host_get_player_name as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"registerCallback".as_ptr(),
            signature: c"(Ljava/lang/String;)J".as_ptr(),
            fn_ptr: host_register_callback as *const () as *mut c_void,
        },
        JniNativeMethod {
            name: c"removeCallback".as_ptr(),
            signature: c"(J)Z".as_ptr(),
            fn_ptr: host_remove_callback as *const () as *mut c_void,
        },
    ];
    let rc = register_natives(env, host_cls, methods.as_ptr(), methods.len() as c_int);
    delete_local_ref(env, host_cls);
    if rc != 0 {
        exception_describe(env);
        exception_clear(env);
        return Err(format!("RegisterNatives falhou com código {rc}"));
    }

    // Resolve the loader class and its static entry points.
    let local_loader = find_class(env, c"io/stainedust/loader/StardustLoader");
    if local_loader.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("Classe StardustLoader não encontrada no classpath".to_string());
    }
    let loader_cls = new_global_ref(env, local_loader);
    delete_local_ref(env, local_loader);

    let init_mid = get_static_method_id(env, loader_cls, c"init", c"(Ljava/lang/String;)I");
    if init_mid.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("StardustLoader.init(String) não encontrado".to_string());
    }
    let tick_mid = get_static_method_id(env, loader_cls, c"dispatchPlayerTick", c"(DDDJ)V");
    if tick_mid.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("StardustLoader.dispatchPlayerTick(DDDJ) não encontrado".to_string());
    }
    let hook_mid = get_static_method_id(env, loader_cls, c"dispatchHook", c"(Ljava/lang/String;)Z");
    if hook_mid.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("StardustLoader.dispatchHook(Ljava/lang/String;)Z não encontrado".to_string());
    }
    let hook_json_mid = get_static_method_id(
        env,
        loader_cls,
        c"dispatchHookJson",
        c"(Ljava/lang/String;Ljava/lang/String;)Z",
    );
    if hook_json_mid.is_null() && exception_check(env) {
        exception_clear(env);
    }
    let mods_mid = get_static_method_id(env, loader_cls, c"getLoadedMods", c"()Ljava/lang/String;");
    if mods_mid.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("StardustLoader.getLoadedMods()Ljava/lang/String; não encontrado".to_string());
    }

    // Resolve io.stainedust.api.HostGenerated.invokeCallback(JLjava/lang/String;)Z.
    let callback_cls = find_class(env, c"io/stainedust/api/HostGenerated");
    if callback_cls.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("Classe io.stainedust.api.HostGenerated não encontrada no classpath".to_string());
    }
    let callback_cls_global = new_global_ref(env, callback_cls);
    delete_local_ref(env, callback_cls);
    let callback_mid = get_static_method_id(
        env,
        callback_cls_global,
        c"invokeCallback",
        c"(JLjava/lang/String;)Z",
    );
    if callback_mid.is_null() {
        exception_describe(env);
        exception_clear(env);
        return Err("HostGenerated.invokeCallback(JLjava/lang/String;)Z não encontrado".to_string());
    }

    // Call StardustLoader.init(mods_dir) to scan and register Java mods.
    let c_mods = CString::new(mods_dir).map_err(|e| e.to_string())?;
    let jmods = new_string_utf(env, &c_mods);
    let init_args = [JValue { l: jmods }];
    let loaded = call_static_int_method_a(env, loader_cls, init_mid, init_args.as_ptr());
    delete_local_ref(env, jmods);
    if exception_check(env) {
        exception_describe(env);
        exception_clear(env);
        return Err("StardustLoader.init lançou uma exceção Java".to_string());
    }

    Ok(JvmHandle {
        _lib: lib,
        jvm,
        loader_cls,
        tick_mid,
        hook_mid,
        hook_json_mid,
        mods_mid,
        callback_cls: callback_cls_global,
        callback_mid,
        loaded,
    })
}

/// Initialise the JVM once (thread-safe) and return how many Java mods loaded.
pub fn ensure_runtime(classpath: &str, mods_dir: &str) -> Result<i32, String> {
    dust_log(&format!("[DustBridge][Java] ensure_runtime classpath={classpath} mods_dir={mods_dir}"));
    let res = JVM.get_or_init(|| unsafe { start_jvm(classpath, mods_dir) });
    match res {
        Ok(handle) => Ok(handle.loaded),
        Err(error) => Err(error.clone()),
    }
}

/// Get the JNI env of the calling thread, attaching it to the JVM if needed.
unsafe fn env_for(jvm: *mut c_void) -> Option<*mut c_void> {
    let get_env: unsafe extern "C" fn(*mut c_void, *mut *mut c_void, c_int) -> c_int =
        slot(jvm, IDX_GET_ENV);
    let mut env: *mut c_void = std::ptr::null_mut();
    let rc = get_env(jvm, &mut env, JNI_VERSION_10);
    if rc == JNI_OK && !env.is_null() {
        return Some(env);
    }
    if rc == JNI_EDETACHED {
        let attach: unsafe extern "C" fn(*mut c_void, *mut *mut c_void, *mut c_void) -> c_int =
            slot(jvm, IDX_ATTACH_CURRENT_THREAD);
        let rc = attach(jvm, &mut env, std::ptr::null_mut());
        if rc == JNI_OK && !env.is_null() {
            return Some(env);
        }
    }
    None
}

/// Update the state that Java reads and call `StardustLoader.dispatchPlayerTick`.
pub fn dispatch_tick(x: f64, y: f64, z: f64, health: i32, tick: i64) {
    {
        let mut s = state();
        s.x = x;
        s.y = y;
        s.z = z;
        s.health = health;
        s.tick = tick;
    }
    let Some(Ok(handle)) = JVM.get() else {
        return;
    };
    unsafe {
        let Some(env) = env_for(handle.jvm) else {
            return;
        };
        let args = [
            JValue { d: x },
            JValue { d: y },
            JValue { d: z },
            JValue { j: tick },
        ];
        call_static_void_method_a(env, handle.loader_cls, handle.tick_mid, args.as_ptr());
        if exception_check(env) {
            exception_describe(env);
            exception_clear(env);
        } else {
            TICK_FORWARDED.fetch_add(1, Ordering::Relaxed);
        }
    }
}

/// Fire a named Java hook and say whether the game may continue.
///
/// `name` é o nome canônico do hook no catálogo (snake_case, ex.:
/// `server_tick`) — a mesma chave que `io.stainedust.api.hook.<Hook>.fire()`
/// despacha no Java (`DustApi.dispatch("<nome>")`) e que um mod registra com
/// `@DustHook("<nome>")`.
///
/// No Java, `StardustLoader.dispatchHook` devolve `CallbackInfo.isCancelled()`:
/// `true` quando algum mod cancelou. Aqui invertemos para o contrato da ponte:
/// **`true` = Continue** (ninguém cancelou), **`false` = Cancel** — é o que os
/// call sites esperam (`if !jni::dispatch_hook(...) { ... }`).
///
/// Sem JVM não há mod que possa cancelar, então devolvemos `true` (Continue):
/// a ausência da ponte não deve travar o jogo. Se a chamada Java lançar
/// exceção, devolvemos `false` (Cancel): na dúvida, não seguimos.
pub fn dispatch_hook(name: &str) -> bool {
    eprintln!("[DustBridge][Java] dispatch_hook(\"{name}\")");
    let Some(Ok(handle)) = JVM.get() else {
        eprintln!(
            "[DustBridge][Java] dispatch_hook(\"{name}\"): JVM não está pronta, retornando Continue"
        );
        return true;
    };
    unsafe {
        let Some(env) = env_for(handle.jvm) else {
            eprintln!(
                "[DustBridge][Java] dispatch_hook(\"{name}\"): env não disponível, retornando Continue"
            );
            return true;
        };
        let cname = match CString::new(name) {
            Ok(s) => s,
            Err(_) => return false,
        };
        let jname = new_string_utf(env, &cname);
        let args = [JValue { l: jname }];
        let result =
            call_static_boolean_method_a(env, handle.loader_cls, handle.hook_mid, args.as_ptr());
        delete_local_ref(env, jname);
        if exception_check(env) {
            exception_describe(env);
            exception_clear(env);
            eprintln!(
                "[DustBridge][Java] dispatch_hook(\"{name}\"): exceção Java, retornando Cancel"
            );
            return false;
        }
        // Java `true` (cancelado) → aqui `false` (Cancel); Java `false` → `true`.
        eprintln!("[DustBridge][Java] dispatch_hook(\"{name}\"): resultado={result}");
        result == 0
    }
}

/// Dispatch a hook with an optional JSON event payload and return any value
/// submitted by Java via `Host.submitHookReturn(hook_id, value_json)`.
#[allow(dead_code)]
pub fn dispatch_hook_json(name: &str, payload_json: &str) -> (bool, Option<String>) {
    let cont = if let Some(Ok(handle)) = JVM.get() {
        if !handle.hook_json_mid.is_null() {
            unsafe {
                if let Some(env) = env_for(handle.jvm) {
                    let cname = match CString::new(name) {
                        Ok(s) => s,
                        Err(_) => return (false, None),
                    };
                    let cpayload = match CString::new(payload_json) {
                        Ok(s) => s,
                        Err(_) => return (false, None),
                    };
                    let jname = new_string_utf(env, &cname);
                    let jpayload = new_string_utf(env, &cpayload);
                    let args = [JValue { l: jname }, JValue { l: jpayload }];
                    let result = call_static_boolean_method_a(
                        env,
                        handle.loader_cls,
                        handle.hook_json_mid,
                        args.as_ptr(),
                    );
                    delete_local_ref(env, jname);
                    delete_local_ref(env, jpayload);
                    if exception_check(env) {
                        exception_describe(env);
                        exception_clear(env);
                        eprintln!(
                            "[DustBridge][Java] dispatch_hook_json(\"{name}\"): exceção Java, retornando Cancel"
                        );
                        false
                    } else {
                        result == 0
                    }
                } else {
                    true
                }
            }
        } else {
            dispatch_hook(name)
        }
    } else {
        true
    };
    let reply = crate::hook_returns::take_last_text(name);
    (cont, reply)
}

/// Invoke a Java callback previously registered via `HostGenerated.registerCallback`.
///
/// `handle` é o u64 devolvido por `registerCallback`. `json` é a serialização
/// dos argumentos do visitor. Retorna `true` quando o Java devolve `true`
/// (continue/ControlFlow::Continue) e `false` em caso de cancelamento/exceção.
pub fn invoke_callback(callback_handle: u64, json: &str) -> bool {
    let Some(Ok(jvm_handle)) = JVM.get() else {
        return false;
    };
    unsafe {
        let Some(env) = env_for(jvm_handle.jvm) else {
            return false;
        };
        if jvm_handle.callback_cls.is_null() || jvm_handle.callback_mid.is_null() {
            return false;
        }
        let jhandle = callback_handle as c_longlong;
        let cjson = match CString::new(json) {
            Ok(s) => s,
            Err(_) => return false,
        };
        let jjson = new_string_utf(env, &cjson);
        if jjson.is_null() {
            return false;
        }
        let args = [JValue { j: jhandle }, JValue { l: jjson }];
        let result = call_static_boolean_method_a(
            env,
            jvm_handle.callback_cls,
            jvm_handle.callback_mid,
            args.as_ptr(),
        );
        delete_local_ref(env, jjson);
        if exception_check(env) {
            exception_describe(env);
            exception_clear(env);
            return false;
        }
        // Java `true` (continue) → aqui `true`; Java `false` (cancel) → `false`.
        result != 0
    }
}

/// Return the mods loaded by Java, one per line.
pub fn loaded_mods() -> Vec<String> {
    let Some(Ok(jvm_handle)) = JVM.get() else {
        return Vec::new();
    };
    unsafe {
        let Some(env) = env_for(jvm_handle.jvm) else {
            return Vec::new();
        };
        let jstr =
            call_static_object_method_a(env, jvm_handle.loader_cls, jvm_handle.mods_mid, std::ptr::null());
        if jstr.is_null() || exception_check(env) {
            exception_clear(env);
            return Vec::new();
        }
        let chars = get_string_utf_chars(env, jstr);
        let text = if chars.is_null() {
            String::new()
        } else {
            CStr::from_ptr(chars).to_string_lossy().into_owned()
        };
        if !chars.is_null() {
            release_string_utf_chars(env, jstr, chars);
        }
        delete_local_ref(env, jstr);
        text.lines()
            .map(str::to_owned)
            .filter(|s| !s.is_empty())
            .collect()
    }
}

/// Destroy the JVM (used only by the offline simulator at exit).
pub fn shutdown() {
    let Some(Ok(handle)) = JVM.get() else {
        return;
    };
    unsafe {
        let destroy: unsafe extern "C" fn(*mut c_void) -> c_int =
            slot(handle.jvm, IDX_DESTROY_JAVA_VM);
        destroy(handle.jvm);
    }
}

/// Default `libjvm.so` path (Termux OpenJDK 25, Android 30 arm64-v8a, NDK r29).
const DEFAULT_LIBJVM: &str =
    "/data/data/com.termux/files/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so";

/// Resolve o caminho do `libjvm.so`: `DUST_LIBJVM` (variável), `SUNRISE_PRIVATE`
/// (privado do app no Android), armazenamento compartilhado (sem variável) ou
/// fallback do Termux.
fn default_libjvm() -> String {
    // 1. Variável de ambiente sempre vence.
    if let Some(p) = std::env::var("DUST_LIBJVM")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
    {
        eprintln!("[DustBridge][Java] DUST_LIBJVM={p}");
        return p;
    }
    // 2. SUNRISE_PRIVATE/jre25 (privado do app no Android).
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
    {
        let p = std::path::Path::new(&private)
            .join("jre25")
            .join("lib")
            .join("server")
            .join("libjvm.so");
        if p.is_file() {
            eprintln!(
                "[DustBridge][Java] libjvm found at SUNRISE_PRIVATE: {}",
                p.display()
            );
            return p.to_string_lossy().into_owned();
        }
        let p2 = std::path::Path::new(&private)
            .join("jre25")
            .join("lib")
            .join("libjvm.so");
        if p2.is_file() {
            eprintln!(
                "[DustBridge][Java] libjvm found at SUNRISE_PRIVATE/lib: {}",
                p2.display()
            );
            return p2.to_string_lossy().into_owned();
        }
        eprintln!(
            "[DustBridge][Java] SUNRISE_PRIVATE={} but no libjvm.so found in jre25/",
            private.to_string_lossy()
        );
    }
    // 3. Armazenamento compartilhado (sem precisar de variável de ambiente).
    if let Some(shared) = crate::shared_storage_dir() {
        let p = std::path::Path::new(&shared)
            .join("jre25")
            .join("lib")
            .join("server")
            .join("libjvm.so");
        if p.is_file() {
            eprintln!("[DustBridge][Java] libjvm found at shared: {}", p.display());
            return p.to_string_lossy().into_owned();
        }
        let p2 = std::path::Path::new(&shared)
            .join("jre25")
            .join("lib")
            .join("libjvm.so");
        if p2.is_file() {
            eprintln!(
                "[DustBridge][Java] libjvm found at shared/lib: {}",
                p2.display()
            );
            return p2.to_string_lossy().into_owned();
        }
        eprintln!(
            "[DustBridge][Java] shared={} but no libjvm.so found in jre25/",
            shared
        );
    }
    eprintln!("[DustBridge][Java] No libjvm.so found anywhere, falling back to Termux default");
    // 4. Padrão do Termux.
    DEFAULT_LIBJVM.to_string()
}
