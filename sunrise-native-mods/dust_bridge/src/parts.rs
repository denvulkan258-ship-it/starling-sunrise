//! Registry for custom Sunrise Parts declared by Java mods.
//!
//! Java mods register part definitions (kind + id + JSON payload) during init;
//! Rust exposes them to the game registration phase.

use std::sync::{Mutex, OnceLock};

#[derive(Debug, Clone)]
#[allow(dead_code)]
pub struct PartEntry {
    pub kind: String,
    pub id: String,
    pub payload_json: String,
}

static PARTS: OnceLock<Mutex<Vec<PartEntry>>> = OnceLock::new();

fn parts() -> &'static Mutex<Vec<PartEntry>> {
    PARTS.get_or_init(|| Mutex::new(Vec::new()))
}

#[allow(dead_code)]
pub fn register(kind: String, id: String, payload_json: String) {
    if let Ok(mut list) = parts().lock() {
        list.push(PartEntry {
            kind,
            id,
            payload_json,
        });
    }
}

#[allow(dead_code)]
pub fn snapshot() -> Vec<PartEntry> {
    if let Ok(list) = parts().lock() {
        list.clone()
    } else {
        Vec::new()
    }
}

#[allow(dead_code)]
pub fn count() -> usize {
    if let Ok(list) = parts().lock() {
        list.len()
    } else {
        0
    }
}

#[allow(dead_code)]
pub fn clear() {
    if let Ok(mut list) = parts().lock() {
        list.clear();
    }
}

#[unsafe(no_mangle)]
#[allow(non_snake_case)]
pub extern "system" fn Java_io_stainedust_api_Host_registerPart(
    env: *mut std::ffi::c_void,
    _cls: *mut std::ffi::c_void,
    kind: *mut std::ffi::c_void,
    id: *mut std::ffi::c_void,
    payload_json: *mut std::ffi::c_void,
) {
    let k = crate::jni::jstring_to_string(env, kind);
    let i = crate::jni::jstring_to_string(env, id);
    let p = crate::jni::jstring_to_string(env, payload_json);
    if !k.is_empty() && !i.is_empty() {
        register(k, i, p);
    }
}
