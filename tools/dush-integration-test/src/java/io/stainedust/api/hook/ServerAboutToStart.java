package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The server is about to open its worlds: nothing of the world is loaded yet (NeoForge's `ServerAboutToStartEvent`, "called before the server begins loading anything"). Vanilla's `MinecraftServer.loadLevel` start. Server-side: the single player server thread once Play is pressed, a dedicated server after its listener has bound. A bind failure skips this event and still reaches `server_stopped`. On a successful open this is followed by `level_load`, `server_starting`, and `server_started`; a failed open skips `server_starting`, `server_started`, and `server_stopping`, still runs `stopServer` teardown (`level_unload` for opened levels), and reaches `server_stopped`. `dedicated` tells a dedicated server from the single player one.
 */
@SideAnnotation(Side.SERVER)
public interface ServerAboutToStart {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void serverAboutToStart(java.lang.Boolean dedicated, CallbackInfo ci);
}