package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The local player right-clicks empty space with an empty `hand`. Client-side only; the server does not receive this event.
 */
@SideAnnotation(Side.CLIENT)
public interface RightClickEmpty {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void rightClickEmpty(java.lang.Object hand, CallbackInfo ci);
}