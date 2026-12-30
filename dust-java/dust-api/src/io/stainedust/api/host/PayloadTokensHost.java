package io.stainedust.api.host;

/**
 * Sunrise host area interface: PayloadTokensHost (1 methods).
 */
public interface PayloadTokensHost {
    /** Side: both | Area: payload_tokens | Rust: {@code fn check_payload_token(&self, token: &PayloadToken) -> Result<(), PayloadSendError>;} */
    Object check_payload_token(Object... args);
}
