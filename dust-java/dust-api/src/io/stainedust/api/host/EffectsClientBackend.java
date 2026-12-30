package io.stainedust.api.host;

/**
 * Sunrise host area interface: EffectsClientBackend (5 methods).
 */
public interface EffectsClientBackend {
    /** Side: client | Area: effects | Rust: {@code fn sound_state(&self, sound: SoundRef) -> Option<SoundState>;} */
    Object sound_state(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn sound_stop(&self, sound: SoundRef) -> bool;} */
    Object sound_stop(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn sound_fade(&self, sound: SoundRef, volume: f32, ticks: u32) -> bool;} */
    Object sound_fade(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn sound_move_to(&self, sound: SoundRef, position: [f64; 3]) -> bool;} */
    Object sound_move_to(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn sound_set_pitch(&self, sound: SoundRef, pitch: f32) -> bool;} */
    Object sound_set_pitch(Object... args);
}
