package io.stainedust.api.host;

/**
 * Sunrise host area interface: ModStateServerHost (4 methods).
 */
public interface ModStateServerHost {
    /** Side: server | Area: mod_state | Rust: {@code fn attachment_validate_write( &self, token: AttachmentWriteToken, ) -> Result<(), AttachmentRowError>;} */
    Object attachment_validate_write(Object... args);

    /** Side: server | Area: mod_state | Rust: {@code fn transaction_lifecycle(&self) -> TransactionLifecycle;} */
    Object transaction_lifecycle(Object... args);

    /** Side: server | Area: mod_state | Rust: {@code fn schedule_task( &mut self, delay_ticks: u32, task: Box<dyn FnOnce(&mut dyn ServerHost)>, ) -> Result<TaskId, ScheduleError>;} */
    Object schedule_task(Object... args);

    /** Side: server | Area: mod_state | Rust: {@code fn cancel_task(&mut self, id: TaskId) -> bool;} */
    Object cancel_task(Object... args);
}
