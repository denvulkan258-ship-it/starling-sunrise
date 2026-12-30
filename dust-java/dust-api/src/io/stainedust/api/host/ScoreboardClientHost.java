package io.stainedust.api.host;

/**
 * Sunrise host area interface: ScoreboardClientHost (1 methods).
 */
public interface ScoreboardClientHost {
    /** Side: client | Area: scoreboard | Rust: {@code fn client_scoreboard(&self) -> Result<Option<&dyn ClientScoreboard>, ClientSessionReadError>;} */
    Object client_scoreboard(Object... args);
}
