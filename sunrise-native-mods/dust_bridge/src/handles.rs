//! Thread-safe handle table for passing opaque Rust/Sunrise objects across JNI.
//!
//! Instead of leaking raw pointers to Java, Rust stores values here and hands
//! Java a stable `u64` handle ID (serialized as a decimal string or `jlong`).

use std::any::Any;
use std::collections::HashMap;
use std::sync::atomic::{AtomicU64, Ordering};
use std::sync::{Mutex, OnceLock};

static NEXT_ID: AtomicU64 = AtomicU64::new(1);
static TABLE: OnceLock<Mutex<HashMap<u64, Box<dyn Any + Send>>>> = OnceLock::new();

fn table() -> &'static Mutex<HashMap<u64, Box<dyn Any + Send>>> {
    TABLE.get_or_init(|| Mutex::new(HashMap::new()))
}

/// Insert an owned value into the handle table and return its opaque handle ID.
#[allow(dead_code)]
pub fn insert<T: Any + Send>(value: T) -> u64 {
    let id = NEXT_ID.fetch_add(1, Ordering::Relaxed);
    if let Ok(mut map) = table().lock() {
        map.insert(id, Box::new(value));
    }
    id
}

/// Borrow a stored value by handle ID for the duration of `f`.
#[allow(dead_code)]
pub fn with<T: Any + Send, R>(id: u64, f: impl FnOnce(&T) -> R) -> Option<R> {
    let map = table().lock().ok()?;
    let val = map.get(&id)?.downcast_ref::<T>()?;
    Some(f(val))
}

/// Remove a handle and drop its backing value.
#[allow(dead_code)]
pub fn remove(id: u64) -> bool {
    if let Ok(mut map) = table().lock() {
        map.remove(&id).is_some()
    } else {
        false
    }
}

/// Parse a decimal handle string passed from Java.
#[allow(dead_code)]
pub fn parse_id(s: &str) -> Option<u64> {
    s.trim().parse::<u64>().ok()
}

/// Drop all stored handles (e.g. on server shutdown).
#[allow(dead_code)]
pub fn clear() {
    if let Ok(mut map) = table().lock() {
        map.clear();
    }
}

// ---------------------------------------------------------------------------
// String <-> primitive/domain codecs for JNI transport (zero dependencies).
// ---------------------------------------------------------------------------

#[allow(dead_code)]
pub fn parse_block_pos(s: &str) -> Option<[i32; 3]> {
    let mut it = s.split(',').map(|p| p.trim().parse::<i32>().ok());
    Some([it.next()??, it.next()??, it.next()??])
}

#[allow(dead_code)]
pub fn format_block_pos(p: [i32; 3]) -> String {
    format!("{},{},{}", p[0], p[1], p[2])
}

#[allow(dead_code)]
pub fn parse_vec3(s: &str) -> Option<[f64; 3]> {
    let mut it = s.split(',').map(|p| p.trim().parse::<f64>().ok());
    Some([it.next()??, it.next()??, it.next()??])
}

#[allow(dead_code)]
pub fn format_vec3(v: [f64; 3]) -> String {
    format!("{},{},{}", v[0], v[1], v[2])
}

#[allow(dead_code)]
pub fn format_opt<T: ToString>(opt: Option<T>) -> String {
    match opt {
        Some(v) => v.to_string(),
        None => String::new(),
    }
}

#[allow(dead_code)]
pub fn parse_opt_i32(s: &str) -> Option<i32> {
    let t = s.trim();
    if t.is_empty() { None } else { t.parse().ok() }
}

#[allow(dead_code)]
pub fn parse_opt_i64(s: &str) -> Option<i64> {
    let t = s.trim();
    if t.is_empty() { None } else { t.parse().ok() }
}

#[allow(dead_code)]
pub fn parse_opt_f32(s: &str) -> Option<f32> {
    let t = s.trim();
    if t.is_empty() { None } else { t.parse().ok() }
}

#[allow(dead_code)]
pub fn parse_opt_f64(s: &str) -> Option<f64> {
    let t = s.trim();
    if t.is_empty() { None } else { t.parse().ok() }
}

#[allow(dead_code)]
pub fn parse_opt_bool(s: &str) -> Option<bool> {
    match s.trim() {
        "true" | "1" => Some(true),
        "false" | "0" => Some(false),
        _ => None,
    }
}

#[allow(dead_code)]
pub fn format_result<T: ToString, E: std::fmt::Debug>(res: Result<T, E>) -> String {
    match res {
        Ok(v) => format!("ok:{}", v.to_string()),
        Err(e) => format!("err:{e:?}"),
    }
}

#[allow(dead_code)]
pub fn format_debug_opt<T: std::fmt::Debug>(opt: Option<T>) -> String {
    match opt {
        Some(v) => format!("{v:?}"),
        None => String::new(),
    }
}

#[allow(dead_code)]
pub fn format_debug_result<T: std::fmt::Debug, E: std::fmt::Debug>(res: Result<T, E>) -> String {
    match res {
        Ok(v) => format!("ok:{v:?}"),
        Err(e) => format!("err:{e:?}"),
    }
}

#[allow(dead_code)]
pub fn format_debug_vec<T: std::fmt::Debug>(items: Vec<T>) -> String {
    let parts: Vec<String> = items.iter().map(|v| format!("{v:?}")).collect();
    format!("[{}]", parts.join(","))
}

#[allow(dead_code)]
pub fn format_handle_opt<T: Any + Send>(opt: Option<T>) -> String {
    match opt {
        Some(v) => insert(v).to_string(),
        None => String::new(),
    }
}

#[allow(dead_code)]
pub fn format_handle_vec<T: Any + Send>(items: Vec<T>) -> String {
    let ids: Vec<String> = items.into_iter().map(|v| insert(v).to_string()).collect();
    format!("[{}]", ids.join(","))
}

#[allow(dead_code)]
pub fn parse_arr<T: std::str::FromStr, const N: usize>(s: &str) -> Option<[T; N]> {
    let mut out = Vec::with_capacity(N);
    for p in s.split(',') {
        out.push(p.trim().parse::<T>().ok()?);
    }
    out.try_into().ok()
}

#[allow(dead_code)]
pub fn format_opt_arr<T: std::fmt::Display, const N: usize>(opt: Option<[T; N]>) -> String {
    match opt {
        Some(v) => v.iter().map(|x| x.to_string()).collect::<Vec<_>>().join(","),
        None => String::new(),
    }
}

/// Borrow a stored handle value by the decimal id Java sent back.
#[allow(dead_code)]
pub fn parse_ref<T: Any + Send + Clone>(s: &str) -> Option<T> {
    let id = parse_id(s)?;
    with(id, |v: &T| v.clone())
}

/// `None` for the empty string, so `Option<ref>` params round-trip with
/// `format_opt`/`format_handle_opt`'s empty-string `None`.
#[allow(dead_code)]
pub fn parse_opt_ref<T: Any + Send + Clone>(s: &str) -> Option<T> {
    let t = s.trim();
    if t.is_empty() {
        None
    } else {
        parse_ref(t)
    }
}

/// A `Result` whose `Ok` carries a handle: `ok:<id>` / `err:<debug>`.
#[allow(dead_code)]
pub fn format_handle_result<T: Any + Send, E: std::fmt::Debug>(res: Result<T, E>) -> String {
    match res {
        Ok(v) => format!("ok:{}", insert(v)),
        Err(e) => format!("err:{e:?}"),
    }
}

/// The same for `Ok(Option<handle>)`: `ok:<id>`, `ok:` for `Ok(None)`.
#[allow(dead_code)]
pub fn format_handle_result_opt<T: Any + Send, E: std::fmt::Debug>(
    res: Result<Option<T>, E>,
) -> String {
    match res {
        Ok(v) => format!("ok:{}", format_handle_opt(v)),
        Err(e) => format!("err:{e:?}"),
    }
}

// ============================================================================
// Callback registry: Java registra um listener e recebe um u64 handle.
// O Rust armazena apenas o controle de ciclo de vida; a invocação real
// ocorre via JNI reverso em `crate::jni::invoke_callback`.
// ============================================================================

static CALLBACK_TABLE: OnceLock<Mutex<std::collections::HashSet<u64>>> =
    OnceLock::new();

fn callback_table() -> &'static Mutex<std::collections::HashSet<u64>> {
    CALLBACK_TABLE.get_or_init(|| Mutex::new(std::collections::HashSet::new()))
}

/// Marca um handle de callback como ativo (chamado pelo Java via `registerCallback`).
#[allow(dead_code)]
pub fn callback_register(handle: u64) {
    if let Ok(mut set) = callback_table().lock() {
        set.insert(handle);
    }
}

/// Remove um handle de callback (chamado pelo Java quando descarta o listener).
#[allow(dead_code)]
pub fn callback_remove(handle: u64) -> bool {
    if let Ok(mut set) = callback_table().lock() {
        set.remove(&handle)
    } else {
        false
    }
}

/// Retorna `true` se o handle ainda está registrado.
#[allow(dead_code)]
pub fn callback_is_registered(handle: u64) -> bool {
    if let Ok(set) = callback_table().lock() {
        set.contains(&handle)
    } else {
        false
    }
}

/// Remove todos os callbacks (ex.: no shutdown do servidor).
#[allow(dead_code)]
pub fn callback_clear() {
    if let Ok(mut set) = callback_table().lock() {
        set.clear();
    }
}
