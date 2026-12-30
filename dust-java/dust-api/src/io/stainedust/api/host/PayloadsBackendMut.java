package io.stainedust.api.host;

/**
 * Sunrise host area interface: PayloadsBackendMut (2 methods).
 */
public interface PayloadsBackendMut {
    /** Side: server | Area: payloads | Rust: {@code fn player_send_payload( &mut self, player: PlayerRef, id: &PayloadId, bytes: PayloadBytes, ) -> Result<PayloadAccepted, PayloadSendError>;} */
    Object player_send_payload(Object... args);

    /** Side: server | Area: payloads | Rust: {@code fn player_send_bundled_payloads( &mut self, player: PlayerRef, bundle: &PayloadBundle, ) -> Result<PayloadAccepted, PayloadSendError>;} */
    Object player_send_bundled_payloads(Object... args);
}
