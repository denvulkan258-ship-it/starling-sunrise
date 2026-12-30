package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Fired once on both dedicated and integrated servers after configured world and level loading (`level_load`), adopted datapack and text setup, spawn preparation, and the initial world save, before `server_started` and before accepting play (matching NeoForge's `ServerStartingEvent` at the end of `DedicatedServer.initServer` and `IntegratedServer.initServer`). Does not fire if startup fails before that point; a failed startup still runs teardown and reaches `server_stopped`.
 */
public final class ServerStarting {
    public static final String ID = "server_starting";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ServerStarting() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
