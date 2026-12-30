package io.stainedust.api.host;

/**
 * Sunrise host area interface: MobsBackend (27 methods).
 */
public interface MobsBackend {
    /** Side: server | Area: mobs | Rust: {@code fn dragon_phase(&self, dragon: DragonRef) -> Option<DragonPhase>;} */
    Object dragon_phase(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn dragon_alive_crystals(&self, dragon: DragonRef) -> Option<i32>;} */
    Object dragon_alive_crystals(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn dragon_previously_killed(&self, dragon: DragonRef) -> Option<bool>;} */
    Object dragon_previously_killed(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_goals(&self, mob: MobRef) -> Option<Vec<MobGoalEntry>>;} */
    Object mob_goals(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_target_goals(&self, mob: MobRef) -> Option<Vec<MobGoalEntry>>;} */
    Object mob_target_goals(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_is_done(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_is_done(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_navigation_speed(&self, mob: MobRef) -> Option<f64>;} */
    Object mob_navigation_speed(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_can_open_doors(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_can_open_doors(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_can_pass_doors(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_can_pass_doors(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_can_float(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_can_float(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_wanted_position(&self, mob: MobRef) -> Option<[f64; 3]>; /// Side: server. /// `MoveControl.getSpeedModifier`: the stored move-control speed. /// None for a stale mob, a client, the dragon or a mob held out of the level. fn mob_speed_modifier(&self, mob: MobRef) -> Option<f64>;} */
    Object mob_wanted_position(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_pathfinding_malus(&self, mob: MobRef, kind: PathType) -> Option<f32>;} */
    Object mob_pathfinding_malus(Object... args);

    /** Side: both | Area: mobs | Rust: {@code fn mob_can_use_portal(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_can_use_portal(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_target(&self, mob: MobRef) -> Option<LivingRef>;} */
    Object mob_target(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_is_aggressive(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_is_aggressive(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_is_in_sitting_pose(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_is_in_sitting_pose(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_persistence_required(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_persistence_required(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_requires_custom_persistence(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_requires_custom_persistence(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_no_ai(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_no_ai(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_ai_paused(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_ai_paused(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_restrict_center(&self, mob: MobRef) -> Option<[i32; 3]>; /// Side: server. /// `Mob.getRestrictRadius`: `-1` while the mob has no restriction. /// None for a stale or unavailable mob, a client, and the dragon. fn mob_restrict_radius(&self, mob: MobRef) -> Option<i32>;} */
    Object mob_restrict_center(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_has_restriction(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_has_restriction(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_is_within_restriction(&self, mob: MobRef, at: [i32; 3]) -> Option<bool>;} */
    Object mob_is_within_restriction(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_left_handed(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_left_handed(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_can_pick_up_loot(&self, mob: MobRef) -> Option<bool>;} */
    Object mob_can_pick_up_loot(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_no_action_time(&self, mob: MobRef) -> Option<i32>;} */
    Object mob_no_action_time(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_raid(&self, mob: MobRef) -> Option<RaidRef>;} */
    Object mob_raid(Object... args);
}
