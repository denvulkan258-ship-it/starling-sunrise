package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A streamed sound (music, a record) has started on `channel` (`PlayStreamingSourceEvent`): `sound` is what is playing, after `play_sound`'s edits. A notice: the channel is an id only and gives no control. Other sounds fire `play_sound_source` instead. Client-side only.
 */
@SideAnnotation(Side.CLIENT)
public interface PlayStreamingSource {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playStreamingSource(java.lang.Object sound, java.lang.Object channel, CallbackInfo ci);
}