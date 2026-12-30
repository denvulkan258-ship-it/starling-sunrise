package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The server has opened its worlds and is about to run its tick loop (NeoForge's `ServerStartedEvent`): every level is loaded, no player has joined, and the first tick has not run. The integrated server's initial world save has completed before `server_starting` and this notice. It saves the world, not an already joined player. Fired once per successful open; failed startup skips it but still reaches `server_stopped`. A listener panic does not undo the initial save or fail startup. It discards that callback's journaled server writes, including nested commits, but not effects made outside the Host transaction journal. `dedicated` distinguishes a dedicated from an integrated server.
 */
public final class ServerStarted {
    public static final String ID = "server_started";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ServerStarted() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
