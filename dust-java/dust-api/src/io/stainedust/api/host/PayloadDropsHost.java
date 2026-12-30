package io.stainedust.api.host;

/**
 * Sunrise host area interface: PayloadDropsHost (1 methods).
 */
public interface PayloadDropsHost {
    /** Side: both | Area: payload_drops | Rust: {@code fn payload_drop_counts( &self, id: &PayloadId, ) -> Result<Option<PayloadDropCounts>, LevelReadError>;} */
    Object payload_drop_counts(Object... args);
}
