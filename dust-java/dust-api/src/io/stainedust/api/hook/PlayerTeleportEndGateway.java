package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player is about to travel through an End gateway at `gateway`. Set `cancel` to leave them at the entrance; the gateway is not consumed and its cooldown does not start. Server-side.
 */
public final class PlayerTeleportEndGateway {
    public static final String ID = "player_teleport_end_gateway";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerTeleportEndGatewayEvent";

    private PlayerTeleportEndGateway() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
