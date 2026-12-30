package io.stainedust.api.host;

/**
 * Sunrise host area interface: AudioClientHost (3 methods).
 */
public interface AudioClientHost {
    /** Side: client | Area: audio | Rust: {@code fn open_audio_stream( &self, _spec: &StreamSpec, _source: Box<dyn AudioStream>, ) -> Result<AudioStreamRef, AudioRefusal>;} */
    Object open_audio_stream(Object... args);

    /** Side: client | Area: audio | Rust: {@code fn microphone_devices(&self) -> Result<Vec<MicDevice>, MicRefusal>;} */
    Object microphone_devices(Object... args);

    /** Side: client | Area: audio | Rust: {@code fn open_microphone(&self, _spec: &MicSpec) -> Result<MicRef, MicRefusal>;} */
    Object open_microphone(Object... args);
}
