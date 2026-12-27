package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A thrown splash or lingering potion applied its hit effects.
 */
@SideAnnotation(Side.SERVER)
public interface PotionSplash {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void potionSplash(java.lang.String item, java.lang.Object pos, CallbackInfo ci);
}