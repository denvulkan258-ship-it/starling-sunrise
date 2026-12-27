package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The server has opened its worlds and is about to run its tick loop (NeoForge's `ServerStartedEvent`): every level is loaded, no player has joined, and the first tick has not run. The integrated server's initial world save has completed before `server_starting` and this notice. It saves the world, not an already joined player. Fired once per successful open; failed startup skips it but still reaches `server_stopped`. A listener panic does not undo the initial save or fail startup. It discards that callback's journaled server writes, including nested commits, but not effects made outside the Host transaction journal. `dedicated` distinguishes a dedicated from an integrated server.
 */
@SideAnnotation(Side.SERVER)
public interface ServerStarted {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void serverStarted(java.lang.Boolean dedicated, CallbackInfo ci);
}