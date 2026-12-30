package io.stainedust.api.host;

/**
 * Sunrise host area interface: ModStateHost (3 methods).
 */
public interface ModStateHost {
    /** Side: both | Area: mod_state | Rust: {@code fn attachment_query( &self, key: &AttachmentCaptureKey<'_>, ) -> Result<AttachmentBatch, AttachmentError>;} */
    Object attachment_query(Object... args);

    /** Side: both | Area: mod_state | Rust: {@code fn attachment_read_scope(&self) -> Result<AttachmentReadScope<'_>, AttachmentRowError>;} */
    Object attachment_read_scope(Object... args);

    /** Side: both | Area: mod_state | Rust: {@code fn attachments(&mut self) -> &mut dyn AttachmentStore;} */
    Object attachments(Object... args);
}
