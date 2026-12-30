package io.stainedust.api.host;

/**
 * Sunrise host area interface: DisplaysServerHost (1 methods).
 */
public interface DisplaysServerHost {
    /** Side: server | Area: displays | Rust: {@code fn display(&self, entity: EntityRef) -> Option<DisplayRef>;} */
    Object display(Object... args);
}
