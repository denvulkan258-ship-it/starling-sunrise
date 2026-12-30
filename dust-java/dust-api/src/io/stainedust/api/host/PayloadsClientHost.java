package io.stainedust.api.host;

/**
 * Sunrise host area interface: PayloadsClientHost (3 methods).
 */
public interface PayloadsClientHost {
    /** Side: client | Area: payloads | Rust: {@code fn send_payload_to_server( &mut self, id: &PayloadId, bytes: PayloadBytes, ) -> Result<PayloadAccepted, PayloadSendError>;} */
    Object send_payload_to_server(Object... args);

    /** Side: client | Area: payloads | Rust: {@code fn has_channel(&self, id: &PayloadId) -> bool;} */
    Object has_channel(Object... args);

    /** Side: client | Area: payloads | Rust: {@code fn server_connection_type(&self) -> Option<ConnectionType>;} */
    Object server_connection_type(Object... args);
}
