package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelEffectsBackendMut (13 methods).
 */
public interface LevelEffectsBackendMut {
    /** Side: server | Area: level_effects | Rust: {@code fn level_play_sound( &mut self, level: LevelRef, sound: &str, at: [f64; 3], source: SoundSource, volume: f32, pitch: f32, except: Option<PlayerRef>, ) -> bool;} */
    Object level_play_sound(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_next_sound_seed(&mut self, level: LevelRef) -> Option<i64>;} */
    Object level_next_sound_seed(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_play_seeded_sound( &mut self, level: LevelRef, sound: &str, at: [f64; 3], source: SoundSource, volume: f32, pitch: f32, except: Option<PlayerRef>, seed: i64, ) -> bool;} */
    Object level_play_seeded_sound(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_send_particles( &mut self, level: LevelRef, options: &ParticleOptions, state: Option<BlockState>, at: [f64; 3], spread: [f64; 3], speed: f64, count: i32, ) -> bool;} */
    Object level_send_particles(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_send_particles_batch( &mut self, level: LevelRef, options: &ParticleOptions, state: Option<BlockState>, positions: &[[f64; 3]], spread: [f64; 3], speed: f64, count: i32, ) -> bool;} */
    Object level_send_particles_batch(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_level_event(&mut self, level: LevelRef, id: i32, pos: [i32; 3], data: i32) -> bool;} */
    Object level_level_event(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_block_break_effect( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> bool;} */
    Object level_block_break_effect(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_global_level_event( &mut self, level: LevelRef, id: i32, pos: [i32; 3], data: i32, ) -> bool;} */
    Object level_global_level_event(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_game_event( &mut self, level: LevelRef, event: &str, at: [f64; 3], context: GameEventContext, ) -> bool;} */
    Object level_game_event(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_explode( &mut self, level: LevelRef, source: Option<EntityRef>, center: [f64; 3], radius: f32, fire: bool, interaction: ExplosionInteraction, settings: ExplosionSettings, ) -> Result<(), ExplodeError>;} */
    Object level_explode(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_explosion_resistance( &mut self, level: LevelRef, pos: [i32; 3], source: Option<EntityRef>, center: [f64; 3], radius: f32, fire: bool, interaction: ExplosionInteraction, ) -> Option<ExplosionResistance>;} */
    Object level_explosion_resistance(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_explosion_resistances( &mut self, level: LevelRef, cells: &ResistanceCells, source: Option<EntityRef>, center: [f64; 3], radius: f32, fire: bool, interaction: ExplosionInteraction, ) -> Result<Vec<ExplosionResistance>, ResistanceCellsError>;} */
    Object level_explosion_resistances(Object... args);

    /** Side: server | Area: level_effects | Rust: {@code fn level_explosion_destroy_blocks( &mut self, level: LevelRef, positions: &[[i32; 3]], source: Option<EntityRef>, center: [f64; 3], radius: f32, fire: bool, interaction: ExplosionInteraction, ) -> Result<u32, ExplosionDestroyError>;} */
    Object level_explosion_destroy_blocks(Object... args);
}
