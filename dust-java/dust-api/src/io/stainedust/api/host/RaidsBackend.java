package io.stainedust.api.host;

/**
 * Sunrise host area interface: RaidsBackend (13 methods).
 */
public interface RaidsBackend {
    /** Side: server | Area: raids | Rust: {@code fn raid_center(&self, raid: RaidRef) -> Option<[i32; 3]>; /// Side: server. /// `Raid.getRaidOmenLevel`: 0 to 5 in play, any value a mod set. fn raid_omen_level(&self, raid: RaidRef) -> Option<i32>;} */
    Object raid_center(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_groups_spawned(&self, raid: RaidRef) -> Option<i32>;} */
    Object raid_groups_spawned(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_num_groups(&self, raid: RaidRef) -> Option<i32>;} */
    Object raid_num_groups(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_has_bonus_wave(&self, raid: RaidRef) -> Option<bool>;} */
    Object raid_has_bonus_wave(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_is_started(&self, raid: RaidRef) -> bool;} */
    Object raid_is_started(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_is_active(&self, raid: RaidRef) -> bool;} */
    Object raid_is_active(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_status(&self, raid: RaidRef) -> Option<RaidStatus>;} */
    Object raid_status(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_total_health(&self, raid: RaidRef) -> Option<f32>;} */
    Object raid_total_health(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_living_health(&self, raid: RaidRef) -> Option<f32>;} */
    Object raid_living_health(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_bar_progress(&self, raid: RaidRef) -> Option<f32>;} */
    Object raid_bar_progress(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_visit_raiders( &self, raid: RaidRef, visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, RaidReadError>;} */
    Object raid_visit_raiders(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_visit_wave_raiders( &self, raid: RaidRef, wave: i32, visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, RaidReadError>;} */
    Object raid_visit_wave_raiders(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_visit_heroes( &self, raid: RaidRef, visit: &mut dyn FnMut(u128) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, RaidReadError>;} */
    Object raid_visit_heroes(Object... args);
}
