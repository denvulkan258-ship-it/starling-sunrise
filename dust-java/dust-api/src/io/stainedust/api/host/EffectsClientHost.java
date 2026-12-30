package io.stainedust.api.host;

/**
 * Sunrise host area interface: EffectsClientHost (11 methods).
 */
public interface EffectsClientHost {
    /** Side: server | Area: effects | Rust: {@code fn muffle_sounds(&mut self, amount: f32, lowpass: f32, ticks: u32, exempt: &[&str]) -> bool;} */
    Object muffle_sounds(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn set_sound_source_scale(&mut self, source: SoundSource, scale: f32);} */
    Object set_sound_source_scale(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn sound_source_scale(&self, source: SoundSource) -> f32;} */
    Object sound_source_scale(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn set_sounds_paused(&mut self, paused: bool);} */
    Object set_sounds_paused(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn play_local_sound(&self, sound: &SoundPlay, after: u32) -> Option<SoundRef>;} */
    Object play_local_sound(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn particle_count(&self) -> u32;} */
    Object particle_count(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn clear_particles(&self) -> bool;} */
    Object clear_particles(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn add_particle(&mut self, options: &ParticleOptions, at: [f64; 3], velocity: [f64; 3]) -> bool; /// Side: client. /// `ClientLevel.createFireworks`: draws a firework's explosions in this client's world as a /// bursting rocket draws them (`FireworkParticles.Starter`): each explosion's shape, colours, /// fade colours, trail and twinkle, one every other tick. The blast, and the crackle after a /// twinkling explosion, play only when `request.audible`, as for a rocket that isn't silent. /// Only the picture and the sound: no entity, no damage, nothing sent to the server, and other /// players see nothing (a mod's server half tells each client half to draw it). True means /// queued; false on a server, without a client player or world, or for non-finite input. /// API @API:client_fireworks@. fn create_fireworks(&mut self, request: &FireworksRequest) -> bool;} */
    Object add_particle(Object... args);

    /** Side: server | Area: effects | Rust: {@code fn sound_events(&self) -> Vec<Identifier>;} */
    Object sound_events(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn audio_devices(&self) -> Vec<String>;} */
    Object audio_devices(Object... args);

    /** Side: client | Area: effects | Rust: {@code fn audio_device(&self) -> String;} */
    Object audio_device(Object... args);
}
