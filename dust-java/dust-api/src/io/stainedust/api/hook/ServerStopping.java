package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Fired once at the start of an orderly server shutdown (NeoForge's `ServerStoppingEvent` in `MinecraftServer.runServer`, after the tick loop exits normally and before `stopServer`), before network shutdown, player disconnect and save, final world save, level unloads, and `server_stopped`. Worlds are still loaded and players are still connected so a mod can save its own data or notify them. The shutdown waits for each listener, so one that blocks here delays the world save and the player disconnects: keep it short, and put joins and flushes of the mod's own threads in `server_stopped`. Not fired on a failed startup or when the tick loop exits with an error or panic: those paths jump directly to `stopServer` teardown and `server_stopped`.
 */
public final class ServerStopping {
    public static final String ID = "server_stopping";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ServerStopping() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
