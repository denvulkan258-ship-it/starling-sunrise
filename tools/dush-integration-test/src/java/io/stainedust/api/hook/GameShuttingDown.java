package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The game process is shutting down, after the client or dedicated server has stopped. Fires once on the process's game thread on an orderly exit, with the host for that side. NeoForge's `GameShuttingDownEvent`.
 */
@SideAnnotation(Side.BOTH)
public interface GameShuttingDown {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void gameShuttingDown(CallbackInfo ci);
}