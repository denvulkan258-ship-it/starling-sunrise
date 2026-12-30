package io.stainedust.api.host;

/**
 * Sunrise host area interface: BossBarsServerHost (3 methods).
 */
public interface BossBarsServerHost {
    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar(&self, id: &str) -> Option<BossBarRef>;} */
    Object boss_bar(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bars(&self) -> Vec<BossBarRef>;} */
    Object boss_bars(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn create_boss_bar( &mut self, id: &str, name: Text, ) -> Result<Option<BossBarRef>, TextFormError>;} */
    Object create_boss_bar(Object... args);
}
