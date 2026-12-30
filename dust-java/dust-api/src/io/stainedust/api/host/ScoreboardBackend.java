package io.stainedust.api.host;

/**
 * Sunrise host area interface: ScoreboardBackend (21 methods).
 */
public interface ScoreboardBackend {
    /** Side: server | Area: scoreboard | Rust: {@code fn objective_name(&self, objective: ObjectiveRef) -> Option<&str>;} */
    Object objective_name(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_criteria(&self, objective: ObjectiveRef) -> Option<&str>;} */
    Object objective_criteria(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_display_name(&self, objective: ObjectiveRef) -> Result<Text, ObjectiveError>;} */
    Object objective_display_name(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_render_type(&self, objective: ObjectiveRef) -> Option<ObjectiveRenderType>;} */
    Object objective_render_type(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_number_format( &self, objective: ObjectiveRef, ) -> Result<Option<NumberFormat>, ObjectiveError>;} */
    Object objective_number_format(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_display_auto_update(&self, objective: ObjectiveRef) -> Option<bool>;} */
    Object objective_display_auto_update(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_visit_slots( &self, objective: ObjectiveRef, visit: &mut dyn FnMut(DisplaySlot) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ObjectiveReadError>;} */
    Object objective_visit_slots(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_score(&self, objective: ObjectiveRef, holder: ScoreHolder) -> Option<i32>;} */
    Object objective_score(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_visit_scores( &self, objective: ObjectiveRef, visit: &mut dyn for<'a> FnMut(ScoreEntry<'a>) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ObjectiveReadError>;} */
    Object objective_visit_scores(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn objective_score_locked(&self, objective: ObjectiveRef, holder: ScoreHolder) -> Option<bool>;} */
    Object objective_score_locked(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_name(&self, team: TeamRef) -> Option<&str>;} */
    Object team_name(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_display_name(&self, team: TeamRef) -> Result<Text, TeamError>;} */
    Object team_display_name(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_color(&self, team: TeamRef) -> Result<Option<TeamColor>, TeamError>;} */
    Object team_color(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_prefix(&self, team: TeamRef) -> Result<Text, TeamError>;} */
    Object team_prefix(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_suffix(&self, team: TeamRef) -> Result<Text, TeamError>;} */
    Object team_suffix(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_friendly_fire(&self, team: TeamRef) -> Option<bool>;} */
    Object team_friendly_fire(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_see_friendly_invisibles(&self, team: TeamRef) -> Option<bool>;} */
    Object team_see_friendly_invisibles(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_name_tag_visibility(&self, team: TeamRef) -> Option<TeamVisibility>;} */
    Object team_name_tag_visibility(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_death_message_visibility(&self, team: TeamRef) -> Option<TeamVisibility>;} */
    Object team_death_message_visibility(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_collision_rule(&self, team: TeamRef) -> Option<CollisionRule>;} */
    Object team_collision_rule(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team_visit_members( &self, team: TeamRef, visit: &mut dyn FnMut(&str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, TeamMembersReadError>;} */
    Object team_visit_members(Object... args);
}
