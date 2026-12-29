//! Command queue: Java (JVM thread) enqueues host commands; `server_tick` drains
//! them on the server thread and calls the real host methods. Results are
//! returned via a oneshot-like callback stored in the command.

use std::sync::Mutex;

pub use crate::generated::commands_gen::HostCommand;

static QUEUE: Mutex<Vec<HostCommand>> = Mutex::new(Vec::new());

pub fn enqueue(cmd: HostCommand) {
    if let Ok(mut q) = QUEUE.lock() {
        q.push(cmd);
    }
}

pub fn drain<F>(mut host_call: F)
where
    F: FnMut(HostCommand),
{
    let mut cmds = Vec::new();
    if let Ok(mut q) = QUEUE.lock() {
        cmds = std::mem::take(&mut *q);
    }
    for cmd in cmds {
        host_call(cmd);
    }
}
