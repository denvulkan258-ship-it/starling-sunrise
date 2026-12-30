package io.stainedust.api.host;

/**
 * Sunrise host area interface: Commands (6 methods).
 */
public interface Commands {
    /** Side: server | Area: services | Rust: {@code fn refresh_commands(&mut self);} */
    Object refresh_commands(Object... args);

    /** Side: server | Area: services | Rust: {@code fn feedback(&mut self, line: Text, broadcast_to_admins: bool) -> Result<(), TextFormError>;} */
    Object feedback(Object... args);

    /** Side: server | Area: services | Rust: {@code fn failure(&mut self, line: Text) -> Result<(), TextFormError>;} */
    Object failure(Object... args);

    /** Side: server | Area: services | Rust: {@code fn run_command(&mut self, line: &str) -> bool;} */
    Object run_command(Object... args);

    /** Side: server | Area: services | Rust: {@code fn run_command_with_output(&mut self, line: &str) -> CommandResult;} */
    Object run_command_with_output(Object... args);

    /** Side: server | Area: services | Rust: {@code fn run_command_with_feedback( &mut self, line: &str, output: Sender<Result<CommandFeedback, TextFormError>>, ) -> bool;} */
    Object run_command_with_feedback(Object... args);
}
