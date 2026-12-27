package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A sculk sensor or shrieker received a vibration for `event` at `pos`. Set `cancel` to suppress its response. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BlockReceiveGame {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockReceiveGame(java.lang.String dimension, java.lang.Object pos, java.lang.String block, java.lang.String event, java.lang.Boolean cancel, CallbackInfo ci);
}