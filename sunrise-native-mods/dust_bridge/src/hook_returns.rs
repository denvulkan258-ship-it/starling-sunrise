//! Return mailbox for `collect` and `replace` hooks.
//!
//! When Rust dispatches a `collect`/`replace` hook to Java, Java can reply
//! with a value (JSON/string, boolean, integer, or float) that Rust consumes
//! immediately after the hook call returns.

use std::collections::HashMap;
use std::sync::{Mutex, OnceLock};

#[derive(Debug, Clone)]
#[allow(dead_code)]
pub enum HookValue {
    Bool(bool),
    Int(i64),
    Float(f64),
    Text(String),
}

static RETURNS: OnceLock<Mutex<HashMap<String, Vec<HookValue>>>> = OnceLock::new();

fn returns() -> &'static Mutex<HashMap<String, Vec<HookValue>>> {
    RETURNS.get_or_init(|| Mutex::new(HashMap::new()))
}

#[allow(dead_code)]
pub fn push_value(hook_id: &str, value: HookValue) {
    if let Ok(mut map) = returns().lock() {
        map.entry(hook_id.to_string()).or_default().push(value);
    }
}

#[allow(dead_code)]
pub fn take_values(hook_id: &str) -> Vec<HookValue> {
    if let Ok(mut map) = returns().lock() {
        map.remove(hook_id).unwrap_or_default()
    } else {
        Vec::new()
    }
}

#[allow(dead_code)]
pub fn take_last_text(hook_id: &str) -> Option<String> {
    take_values(hook_id).into_iter().rev().find_map(|v| match v {
        HookValue::Text(s) => Some(s),
        _ => None,
    })
}

#[allow(dead_code)]
pub fn clear() {
    if let Ok(mut map) = returns().lock() {
        map.clear();
    }
}

#[unsafe(no_mangle)]
#[allow(non_snake_case)]
pub extern "system" fn Java_io_stainedust_api_Host_submitHookReturn(
    env: *mut std::ffi::c_void,
    _cls: *mut std::ffi::c_void,
    hook_id: *mut std::ffi::c_void,
    value_json: *mut std::ffi::c_void,
) {
    let id = crate::jni::jstring_to_string(env, hook_id);
    let val = crate::jni::jstring_to_string(env, value_json);
    if !id.is_empty() {
        push_value(&id, HookValue::Text(val));
    }
}
