package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An item was placed on a campfire at `pos` and began cooking.
 */
@SideAnnotation(Side.SERVER)
public interface CampfireStart {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void campfireStart(java.lang.Object pos, java.lang.String item, CallbackInfo ci);
}