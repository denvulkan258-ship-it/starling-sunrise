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
