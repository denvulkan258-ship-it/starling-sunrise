package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Fired once on both dedicated and integrated servers after configured world and level loading (`level_load`), adopted datapack and text setup, spawn preparation, and the initial world save, before `server_started` and before accepting play (matching NeoForge's `ServerStartingEvent` at the end of `DedicatedServer.initServer` and `IntegratedServer.initServer`). Does not fire if startup fails before that point; a failed startup still runs teardown and reaches `server_stopped`.
 */
@SideAnnotation(Side.SERVER)
public interface ServerStarting {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void serverStarting(java.lang.Boolean dedicated, CallbackInfo ci);
}