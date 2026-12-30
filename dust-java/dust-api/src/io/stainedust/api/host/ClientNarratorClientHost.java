package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientNarratorClientHost (1 methods).
 */
public interface ClientNarratorClientHost {
    /** Side: client | Area: client_narrator | Rust: {@code fn narrate(&mut self, text: &Text, when: Narration) -> Result<(), NarrateError>;} */
    Object narrate(Object... args);
}
