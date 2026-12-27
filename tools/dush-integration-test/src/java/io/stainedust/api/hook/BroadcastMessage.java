package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server broadcast line is about to be logged and sent. Change `line` or set `cancel` to drop it.
 */
@SideAnnotation(Side.SERVER)
public interface BroadcastMessage {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void broadcastMessage(java.lang.Object line, java.lang.Boolean cancel, CallbackInfo ci);
}