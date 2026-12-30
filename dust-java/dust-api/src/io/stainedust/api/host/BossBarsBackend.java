package io.stainedust.api.host;

/**
 * Sunrise host area interface: BossBarsBackend (11 methods).
 */
public interface BossBarsBackend {
    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_id(&self, bar: BossBarRef) -> Option<String>;} */
    Object boss_bar_id(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_name(&self, bar: BossBarRef) -> Result<Option<Text>, TextFormError>;} */
    Object boss_bar_name(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_color(&self, bar: BossBarRef) -> Option<BossBarColor>;} */
    Object boss_bar_color(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_overlay(&self, bar: BossBarRef) -> Option<BossBarOverlay>;} */
    Object boss_bar_overlay(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_darken_screen(&self, bar: BossBarRef) -> Option<bool>;} */
    Object boss_bar_darken_screen(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_play_boss_music(&self, bar: BossBarRef) -> Option<bool>;} */
    Object boss_bar_play_boss_music(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_create_world_fog(&self, bar: BossBarRef) -> Option<bool>;} */
    Object boss_bar_create_world_fog(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_value(&self, bar: BossBarRef) -> Option<i32>;} */
    Object boss_bar_value(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_max(&self, bar: BossBarRef) -> Option<i32>;} */
    Object boss_bar_max(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_visible(&self, bar: BossBarRef) -> Option<bool>;} */
    Object boss_bar_visible(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_players(&self, bar: BossBarRef) -> Option<Vec<PlayerRef>>;} */
    Object boss_bar_players(Object... args);
}
