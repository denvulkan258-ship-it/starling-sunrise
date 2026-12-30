package io.stainedust.api.host;

/**
 * Sunrise host area interface: BossBarsBackendMut (12 methods).
 */
public interface BossBarsBackendMut {
    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_name(&mut self, bar: BossBarRef, name: Text) -> Result<bool, TextFormError>;} */
    Object boss_bar_set_name(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_color(&mut self, bar: BossBarRef, color: BossBarColor) -> bool;} */
    Object boss_bar_set_color(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_overlay(&mut self, bar: BossBarRef, overlay: BossBarOverlay) -> bool;} */
    Object boss_bar_set_overlay(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_darken_screen(&mut self, bar: BossBarRef, darken: bool) -> bool;} */
    Object boss_bar_set_darken_screen(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_play_boss_music(&mut self, bar: BossBarRef, music: bool) -> bool;} */
    Object boss_bar_set_play_boss_music(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_create_world_fog(&mut self, bar: BossBarRef, fog: bool) -> bool;} */
    Object boss_bar_set_create_world_fog(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_value(&mut self, bar: BossBarRef, value: i32) -> bool;} */
    Object boss_bar_set_value(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_max(&mut self, bar: BossBarRef, max: i32) -> bool;} */
    Object boss_bar_set_max(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_set_visible(&mut self, bar: BossBarRef, visible: bool) -> bool;} */
    Object boss_bar_set_visible(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_add_player(&mut self, bar: BossBarRef, player: PlayerRef) -> bool;} */
    Object boss_bar_add_player(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_remove_player(&mut self, bar: BossBarRef, player: PlayerRef) -> bool;} */
    Object boss_bar_remove_player(Object... args);

    /** Side: server | Area: boss_bars | Rust: {@code fn boss_bar_remove(&mut self, bar: BossBarRef) -> bool;} */
    Object boss_bar_remove(Object... args);
}
