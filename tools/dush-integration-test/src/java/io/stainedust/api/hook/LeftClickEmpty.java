package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The local player left-clicks empty space, with any main-hand stack. Client-side only; the server does not receive this event.
 */
@SideAnnotation(Side.CLIENT)
public interface LeftClickEmpty {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void leftClickEmpty(CallbackInfo ci);
}