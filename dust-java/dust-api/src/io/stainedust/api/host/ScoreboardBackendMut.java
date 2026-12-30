package io.stainedust.api.host;

/**
 * Sunrise host area interface: ScoreboardBackendMut (21 methods).
 */
public interface ScoreboardBackendMut {
    /** Side: server | Area: scoreboard | Rust: {@code fn objective_set_display_name( &mut self, objective: ObjectiveRef, name: Text, ) -> Result<(), ObjectiveError>;} */
    Object objective_set_display_name(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_set_render_type( &mut self, objective: ObjectiveRef, render_type: ObjectiveRenderType, ) -> bool;} */
    Object objective_set_render_type(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_set_number_format( &mut self, objective: ObjectiveRef, format: Option<NumberFormat>, ) -> Result<(), ObjectiveError>;} */
    Object objective_set_number_format(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_set_display_auto_update(&mut self, objective: ObjectiveRef, auto: bool) -> bool;} */
    Object objective_set_display_auto_update(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_set_score( &mut self, objective: ObjectiveRef, holder: ScoreHolder, value: i32, ) -> Result<(), ObjectiveError>;} */
    Object objective_set_score(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_add_score( &mut self, objective: ObjectiveRef, holder: ScoreHolder, delta: i32, ) -> Result<i32, ObjectiveError>;} */
    Object objective_add_score(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_reset_score(&mut self, objective: ObjectiveRef, holder: ScoreHolder) -> bool;} */
    Object objective_reset_score(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_set_score_locked( &mut self, objective: ObjectiveRef, holder: ScoreHolder, locked: bool, ) -> bool;} */
    Object objective_set_score_locked(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_remove(&mut self, objective: ObjectiveRef) -> bool;} */
    Object objective_remove(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_display_name(&mut self, team: TeamRef, name: Text) -> Result<(), TeamError>;} */
    Object team_set_display_name(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_color(&mut self, team: TeamRef, color: Option<TeamColor>) -> bool;} */
    Object team_set_color(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_prefix(&mut self, team: TeamRef, prefix: Text) -> Result<(), TeamError>;} */
    Object team_set_prefix(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_suffix(&mut self, team: TeamRef, suffix: Text) -> Result<(), TeamError>;} */
    Object team_set_suffix(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_friendly_fire(&mut self, team: TeamRef, allowed: bool) -> bool;} */
    Object team_set_friendly_fire(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_see_friendly_invisibles(&mut self, team: TeamRef, allowed: bool) -> bool;} */
    Object team_set_see_friendly_invisibles(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_name_tag_visibility(&mut self, team: TeamRef, visibility: TeamVisibility) -> bool;} */
    Object team_set_name_tag_visibility(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_death_message_visibility( &mut self, team: TeamRef, visibility: TeamVisibility, ) -> bool;} */
    Object team_set_death_message_visibility(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_set_collision_rule(&mut self, team: TeamRef, rule: CollisionRule) -> bool;} */
    Object team_set_collision_rule(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_join(&mut self, team: TeamRef, holder: ScoreHolder) -> Result<bool, TeamError>;} */
    Object team_join(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_leave(&mut self, team: TeamRef, holder: ScoreHolder) -> bool;} */
    Object team_leave(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_remove(&mut self, team: TeamRef) -> bool;} */
    Object team_remove(Object... args);
}
