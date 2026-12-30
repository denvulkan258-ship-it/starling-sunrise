package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before client disconnect teardown (`Minecraft.disconnect`, NeoForge's `ClientPlayerNetworkEvent.LoggingOut`). Fires once per actual client disconnect before the client level, handles, or session are torn down, including no-player disconnect transitions where both `player` and `game_mode` are `None`. Does not fire on a dimension change or reconfiguration. Client-side.
 */
public final class ClientPlayerLoggingOut {
    public static final String ID = "client_player_logging_out";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ClientPlayerLoggingOut() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
