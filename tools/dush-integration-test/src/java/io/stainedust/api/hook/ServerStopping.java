package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Fired once at the start of an orderly server shutdown (NeoForge's `ServerStoppingEvent` in `MinecraftServer.runServer`, after the tick loop exits normally and before `stopServer`), before network shutdown, player disconnect and save, final world save, level unloads, and `server_stopped`. Worlds are still loaded and players are still connected so a mod can save its own data or notify them. The shutdown waits for each listener, so one that blocks here delays the world save and the player disconnects: keep it short, and put joins and flushes of the mod's own threads in `server_stopped`. Not fired on a failed startup or when the tick loop exits with an error or panic: those paths jump directly to `stopServer` teardown and `server_stopped`.
 */
@SideAnnotation(Side.SERVER)
public interface ServerStopping {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void serverStopping(java.lang.Boolean dedicated, CallbackInfo ci);
}