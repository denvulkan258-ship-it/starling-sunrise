package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The client accepted a play login and initialized its level and player identity (NeoForge's `ClientPlayerNetworkEvent.LoggingIn`). `player_id` is the server's entity ID. Client-side, once per connection, including single player.
 */
public final class ClientPlayerLoggingIn {
    public static final String ID = "client_player_logging_in";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ClientPlayerLoggingIn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
