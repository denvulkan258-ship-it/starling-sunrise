package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The server is about to open its worlds: nothing of the world is loaded yet (NeoForge's `ServerAboutToStartEvent`, "called before the server begins loading anything"). Vanilla's `MinecraftServer.loadLevel` start. Server-side: the single player server thread once Play is pressed, a dedicated server after its listener has bound. A bind failure skips this event and still reaches `server_stopped`. On a successful open this is followed by `level_load`, `server_starting`, and `server_started`; a failed open skips `server_starting`, `server_started`, and `server_stopping`, still runs `stopServer` teardown (`level_unload` for opened levels), and reaches `server_stopped`. `dedicated` tells a dedicated server from the single player one.
 */
public final class ServerAboutToStart {
    public static final String ID = "server_about_to_start";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ServerAboutToStart() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
