package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Asked before a mining hit sound, including the initial hit, every fourth breaking tick, and the level-event route. Return Flow::Cancel when the part handled the sound through ClientHost and vanilla should stay silent. Otherwise vanilla plays the state's hit sound at (volume + 1) / 8 and pitch * 0.5. The position and face identify the current hit; sculk growth is outside this hook.
 */
@SideAnnotation(Side.CLIENT)
public interface PlayHitSound {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playHitSound(java.lang.Object state, java.lang.Object pos, java.lang.Object face, java.lang.Boolean cancel, CallbackInfo ci);
}