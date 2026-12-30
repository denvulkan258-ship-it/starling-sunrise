package io.stainedust.api.host;

/**
 * Sunrise host area interface: MobsBackendMut (31 methods).
 */
public interface MobsBackendMut {
    /** Side: server | Area: mobs | Rust: {@code fn initialize_pending_child( &mut self, child: UnspawnedMob, action: u64, ) -> Result<UnspawnedMob, UnspawnedMobError>;} */
    Object initialize_pending_child(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn dragon_set_phase(&mut self, dragon: DragonRef, phase: DragonPhase) -> bool;} */
    Object dragon_set_phase(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_add_goal(&mut self, mob: MobRef, priority: i32, goal: &GoalSpec) -> bool;} */
    Object mob_add_goal(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_add_target_goal(&mut self, mob: MobRef, priority: i32, goal: &GoalSpec) -> bool;} */
    Object mob_add_target_goal(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_remove_goal(&mut self, mob: MobRef, id: &str) -> Option<usize>;} */
    Object mob_remove_goal(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_remove_target_goal(&mut self, mob: MobRef, id: &str) -> Option<usize>;} */
    Object mob_remove_target_goal(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_move_to(&mut self, mob: MobRef, at: [f64; 3], speed: f64) -> bool;} */
    Object mob_move_to(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_move_to_path( &mut self, mob: MobRef, nodes: Vec<PathNode>, speed: f64, ) -> Result<(), MoveToPathError>;} */
    Object mob_move_to_path(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_stop(&mut self, mob: MobRef) -> bool;} */
    Object mob_stop(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_navigation_speed(&mut self, mob: MobRef, speed: f64) -> bool;} */
    Object mob_set_navigation_speed(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_can_open_doors(&mut self, mob: MobRef, value: bool) -> bool;} */
    Object mob_set_can_open_doors(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_can_pass_doors(&mut self, mob: MobRef, value: bool) -> bool;} */
    Object mob_set_can_pass_doors(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_can_float(&mut self, mob: MobRef, value: bool) -> bool;} */
    Object mob_set_can_float(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_pathfinding_malus(&mut self, mob: MobRef, kind: PathType, malus: f32) -> bool;} */
    Object mob_set_pathfinding_malus(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_target(&mut self, mob: MobRef, target: Option<LivingRef>) -> bool;} */
    Object mob_set_target(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_aggressive(&mut self, mob: MobRef, value: bool) -> bool;} */
    Object mob_set_aggressive(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_persistence_required(&mut self, mob: MobRef) -> bool;} */
    Object mob_set_persistence_required(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_in_sitting_pose(&mut self, mob: MobRef, sitting: bool) -> bool;} */
    Object mob_set_in_sitting_pose(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_no_ai(&mut self, mob: MobRef, no_ai: bool) -> bool;} */
    Object mob_set_no_ai(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_ai_paused(&mut self, mob: MobRef, paused: bool) -> Result<(), MobAiPauseRefusal>;} */
    Object mob_set_ai_paused(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_baby(&mut self, mob: MobRef, baby: bool) -> bool;} */
    Object mob_set_baby(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_look_at(&mut self, mob: MobRef, at: [f64; 3]) -> bool;} */
    Object mob_look_at(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_wanted_position( &mut self, mob: MobRef, at: [f64; 3], speed: f64, ) -> Result<bool, WantedPositionError>;} */
    Object mob_set_wanted_position(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_slime_direction( &mut self, mob: MobRef, yaw: f32, aggressive: bool, speed: f64, ) -> bool;} */
    Object mob_set_slime_direction(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_jump(&mut self, mob: MobRef) -> bool;} */
    Object mob_jump(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_do_hurt_target(&mut self, mob: MobRef, target: EntityRef) -> Result<bool, AttackRefused>; /// Side: server. /// `Mob.restrictTo(pos, radius)`: the home area the mob keeps to — its /// own stroll and wander goals pick their positions inside it, as a /// lead's and a guardian's home do. Radius `-1` clears the restriction /// while keeping `pos` as the center, `clear_restriction`'s shape. The /// area is saved with the mob (`home_pos`, `home_radius`). False for a /// stale or unavailable mob, a client, and the dragon. fn mob_restrict_to(&mut self, mob: MobRef, at: [i32; 3], radius: i32) -> bool;} */
    Object mob_do_hurt_target(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_clear_restriction(&mut self, mob: MobRef) -> bool;} */
    Object mob_clear_restriction(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_left_handed(&mut self, mob: MobRef, left_handed: bool) -> bool;} */
    Object mob_set_left_handed(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_can_pick_up_loot(&mut self, mob: MobRef, can_pick_up: bool) -> bool;} */
    Object mob_set_can_pick_up_loot(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_no_action_time(&mut self, mob: MobRef, ticks: i32) -> bool;} */
    Object mob_set_no_action_time(Object... args);

    /** Side: server | Area: mobs | Rust: {@code fn mob_set_brain_target(&mut self, mob: MobRef, target: Option<LivingRef>) -> bool;} */
    Object mob_set_brain_target(Object... args);
}
