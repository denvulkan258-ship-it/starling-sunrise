//! Command queue: Java (JVM thread) enqueues host commands on the side's own
//! queue; `server_tick` drains the server queue and `client_tick_post` the
//! client queue, so a command is never taken by the wrong dispatcher (a client
//! arm drained by the server host would be dropped and leave Java blocked on
//! its reply). Results are returned via a oneshot-like callback stored in the
//! command.

use std::sync::Mutex;

pub use crate::generated::commands_gen::HostCommand;

static SERVER_QUEUE: Mutex<Vec<HostCommand>> = Mutex::new(Vec::new());
static CLIENT_QUEUE: Mutex<Vec<HostCommand>> = Mutex::new(Vec::new());

pub fn enqueue_server(cmd: HostCommand) {
    if let Ok(mut q) = SERVER_QUEUE.lock() {
        q.push(cmd);
    }
}

pub fn enqueue_client(cmd: HostCommand) {
    if let Ok(mut q) = CLIENT_QUEUE.lock() {
        q.push(cmd);
    }
}

fn drain_from<F>(queue: &Mutex<Vec<HostCommand>>, mut host_call: F)
where
    F: FnMut(HostCommand),
{
    let mut cmds = Vec::new();
    if let Ok(mut q) = queue.lock() {
        cmds = std::mem::take(&mut *q);
    }
    for cmd in cmds {
        host_call(cmd);
    }
}

/// Drain the server queue with the live `ServerHost` on the server thread.
pub fn drain_server<F>(host_call: F)
where
    F: FnMut(HostCommand),
{
    drain_from(&SERVER_QUEUE, host_call)
}

/// Drain the client queue with the live `ClientHost` on the client thread.
pub fn drain_client<F>(host_call: F)
where
    F: FnMut(HostCommand),
{
    drain_from(&CLIENT_QUEUE, host_call)
}
