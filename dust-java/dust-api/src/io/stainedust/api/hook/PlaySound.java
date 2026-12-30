package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `starting` is true for starts and loop replays, false for a live channel refresh. A ticking sound's live refresh applies volume, pitch and `effects` transiently; a refresh for a category volume change applies volume and pitch. `None` stops the channel. Base volume and pitch edits, including zero, negative and infinite values, go through `SoundEngine.calculateVolume` and `calculatePitch`, as they do in `play_local_sound`, at a start and at a live refresh alike. Invalid `effects` (`SoundEffects::valid`) refuse playback. A sound is about to play (`PlaySoundEvent`, vanilla's `SoundEngine.play`): `original` is the sound as asked for, `sound` starts as a copy of it. Edit `sound` (its volume, pitch, source, position, identifier, looping, delay, attenuation, relativeness or `effects`) to change what plays, or set it to `None` to play nothing. `effects` (`SoundEffects`) is the mixer's DSP for this one sound: its gain, a low-pass and a high-pass on the direct sound and sends to the shared `room`, `hall` and `cavern` reverbs, each in a fixed range (`SoundEffects::valid`: a value out of range, NaN or an infinity refuses the play, never clamped). A sound that doesn't tick keeps the effects it started with. It is asked before the engine's own checks (output open, sound resolved, volume, channel pool), for every sound the client plays through the sound engine, so answer fast; later mods see earlier mods' edits in `sound` and the sound as asked for in `original`. A new `identifier` is resolved again, with its own weighted pick. The listener gets the `ClientHost`. A start fires inside the play call itself and plays at once with the answer, as vanilla's `SoundEngine.play` does; a live refresh fires once per audio tick and applies at that tick. Client-side only; a server has no sound. `instance` is an engine-local sound instance id, unchanged across its live updates.
 */
public final class PlaySound {
    public static final String ID = "play_sound";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlaySoundEvent";

    private PlaySound() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
