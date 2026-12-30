package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelWorldBorderBackend (4 methods).
 */
public interface LevelWorldBorderBackend {
    /** Side: server | Area: level_world_border | Rust: {@code fn level_world_border(&self, level: LevelRef) -> Option<[f64; 4]>; } /// The handles' writes of the `level_world_border` area, implemented by the game and reached through [`BackendMut`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait LevelWorldBorderBackendMut { /// Side: server. /// Sets the named level's border center (`WorldBorder.setCenter`). Finite centers /// aren't subject to `/worldborder center`'s argument range: the extent itself clips /// its edges to the absolute bounds. Every successful write notifies the level's /// watchers and fires `world_border_center_changed`, including equal-value writes. /// A nested write skips callbacks for this hook already running on this thread. /// Returns `false` and logs the refusal for invalid geometry, a stale handle, /// a closed level or a client. fn level_set_world_border_center(&mut self, level: LevelRef, center: [f64; 2]) -> bool;} */
    Object level_world_border(Object... args);

    /** Side: server | Area: level_world_border | Rust: {@code fn level_set_world_border_size(&mut self, level: LevelRef, size: f64, ticks: i64) -> bool;} */
    Object level_set_world_border_size(Object... args);

    /** Side: server | Area: level_world_border | Rust: {@code fn level_set_world_border_damage( &mut self, level: LevelRef, per_block: f64, safe_zone: f64, ) -> bool;} */
    Object level_set_world_border_damage(Object... args);

    /** Side: server | Area: level_world_border | Rust: {@code fn level_set_world_border_warning( &mut self, level: LevelRef, distance: i32, ticks: i32, ) -> bool;} */
    Object level_set_world_border_warning(Object... args);
}
