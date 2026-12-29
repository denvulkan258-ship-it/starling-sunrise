//! Command queue: Java (JVM thread) enqueues host commands; `server_tick` drains
//! them on the server thread and calls the real host methods. Results are
//! returned via a oneshot-like callback stored in the command.

use std::sync::Mutex;

#[derive(Debug)]
pub enum HostCommand {
    // Example: read player X. Add one variant per host method (codegen).
    GetPlayerX {
        reply: std::sync::mpsc::Sender<f64>,
    },
    // TODO: 1533 more variants, one per host method.
}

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
