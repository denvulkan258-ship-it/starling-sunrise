package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The normal menu blur request, before finite/range validation. None disables it.
 */
@SideAnnotation(Side.CLIENT)
public interface MenuBackground {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void menuBackground(java.util.Optional<java.lang.Float> radius, CallbackInfo ci);
}