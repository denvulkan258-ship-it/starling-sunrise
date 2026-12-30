package io.stainedust.api.host;

/**
 * Sunrise host area interface: Messages (1 methods).
 */
public interface Messages {
    /** Side: server | Area: services | Rust: {@code fn broadcast(&self, line: Text) -> Result<(), TextFormError>;} */
    Object broadcast(Object... args);
}
