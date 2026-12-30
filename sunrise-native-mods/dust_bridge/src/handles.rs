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
