package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityActionsBackendMut (8 methods).
 */
public interface EntityActionsBackendMut {
    /** Side: server | Area: entity_actions | Rust: {@code fn entity_run_command( &mut self, entity: EntityRef, line: &str, level: PermissionLevel, suppress_output: bool, ) -> bool;} */
    Object entity_run_command(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_run_command_with_output( &mut self, entity: EntityRef, line: &str, level: PermissionLevel, suppress_output: bool, ) -> CommandResult;} */
    Object entity_run_command_with_output(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_spawn_at_location( &mut self, entity: EntityRef, stack: ItemStack, y_offset: f32, ) -> Result<Option<EntityRef>, StackWriteError>;} */
    Object entity_spawn_at_location(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_play_sound( &mut self, entity: EntityRef, sound: &str, volume: f32, pitch: f32, ) -> bool;} */
    Object entity_play_sound(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_game_event(&mut self, entity: EntityRef, event: &str) -> bool;} */
    Object entity_game_event(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_broadcast_event(&mut self, entity: EntityRef, id: u8) -> bool;} */
    Object entity_broadcast_event(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_play_bound_sound( &mut self, entity: EntityRef, sound: &str, source: SoundSource, volume: f32, pitch: f32, ) -> bool;} */
    Object entity_play_bound_sound(Object... args);

    /** Side: server | Area: entity_actions | Rust: {@code fn entity_play_seeded_bound_sound( &mut self, entity: EntityRef, sound: &str, source: SoundSource, volume: f32, pitch: f32, except: Option<PlayerRef>, seed: i64, ) -> bool;} */
    Object entity_play_seeded_bound_sound(Object... args);
}
