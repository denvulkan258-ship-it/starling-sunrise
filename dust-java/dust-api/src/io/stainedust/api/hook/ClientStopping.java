package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The client is closing: it fires once per game process, on the render thread, when the game shuts down, after the world the player was in is left and saved, while the game still holds its settings and resources, so a listener can read them through the `ClientHost` and save its own client state. It is the closing counterpart of `client_setup`. Closing the window, a quit shortcut and the process's stop signals all reach it; a crash does not. A dedicated server has no client and never fires it (`server_stopping` is its stop). Fabric's `ClientLifecycleEvents.CLIENT_STOPPING` fires earlier, before the integrated server stops, so it is not a counterpart. NeoForge has no event for this moment. A listener is a pure function of its `ClientHost` reads and its own state.
 */
public final class ClientStopping {
    public static final String ID = "client_stopping";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ClientStopping() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
