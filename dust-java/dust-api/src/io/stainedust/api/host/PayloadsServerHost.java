package io.stainedust.api.host;

/**
 * Sunrise host area interface: PayloadsServerHost (2 methods).
 */
public interface PayloadsServerHost {
    /** Side: server | Area: payloads | Rust: {@code fn players_send_payload( &mut self, players: &[PlayerRef], id: &PayloadId, bytes: PayloadBytes, ) -> u32;} */
    Object players_send_payload(Object... args);

    /** Side: server | Area: payloads | Rust: {@code fn send_bundled_payloads( &mut self, players: &[PlayerRef], bundle: &PayloadBundle, ) -> Result<u32, PayloadSendError>;} */
    Object send_bundled_payloads(Object... args);
}
