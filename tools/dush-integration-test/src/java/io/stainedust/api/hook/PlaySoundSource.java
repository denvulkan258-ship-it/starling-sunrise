package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A sound that is not streamed has started on `channel` (`PlaySoundSourceEvent`), after the engine set its pitch, volume, attenuation, looping and position: `sound` is what is playing, after `play_sound`'s edits. A notice: the channel is an id only and gives no control. Streamed sounds (music, records) fire `play_streaming_source` instead. Client-side only.
 */
@SideAnnotation(Side.CLIENT)
public interface PlaySoundSource {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playSoundSource(java.lang.Object sound, java.lang.Object channel, CallbackInfo ci);
}