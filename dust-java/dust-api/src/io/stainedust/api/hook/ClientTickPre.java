package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Once every client tick, paused or not and on the title screen too, before the window's tick runs (NeoForge's `ClientTickEvent.Pre`): the window's `Game` only, so not on a server's own tick (`server_tick` is that moment). Client-side.
 */
public final class ClientTickPre {
    public static final String ID = "client_tick_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ClientTickPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
