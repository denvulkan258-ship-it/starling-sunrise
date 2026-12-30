package io.stainedust.api.host;

/**
 * Sunrise host area interface: ScoreboardServerHost (9 methods).
 */
public interface ScoreboardServerHost {
    /** Side: server | Area: scoreboard | Rust: {@code fn objective(&self, name: &str) -> Option<ObjectiveRef>;} */
    Object objective(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn visit_objectives( &self, visit: &mut dyn FnMut(ObjectiveRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;} */
    Object visit_objectives(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn add_objective( &mut self, name: &str, criteria: &str, display_name: Text, render_type: ObjectiveRenderType, ) -> Result<ObjectiveRef, ObjectiveError>;} */
    Object add_objective(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn display_slot_objective(&self, slot: DisplaySlot) -> Option<ObjectiveRef>;} */
    Object display_slot_objective(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn set_display_slot(&mut self, slot: DisplaySlot, objective: Option<ObjectiveRef>) -> bool;} */
    Object set_display_slot(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn team(&self, name: &str) -> Option<TeamRef>;} */
    Object team(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn visit_teams( &self, visit: &mut dyn FnMut(TeamRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;} */
    Object visit_teams(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn add_team(&mut self, name: &str) -> Result<TeamRef, TeamError>;} */
    Object add_team(Object... args);

    /** Side: server | Area: scoreboard | Rust: {@code fn holder_team(&self, holder: ScoreHolder) -> Option<TeamRef>;} */
    Object holder_team(Object... args);
}
