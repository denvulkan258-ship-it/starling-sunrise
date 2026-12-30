package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's sprint started or stopped: their client sent `START_SPRINTING` or `STOP_SPRINTING` (the sprint key, a double tap forward, or letting go) and the server's player is now `sprinting` (vanilla's `setSprinting` in `handlePlayerCommand`). Heard only when it changes. It cannot be stopped, and it hears what the client asks, not what the server does: a sprint that ends by itself (a hit's knockback, hunger, a wall) is not reported. The player's state is swapped in, so the helpers and `PlayerRef::tell` work. Once for each change, on a server.
 */
public final class PlayerSprint {
    public static final String ID = "player_sprint";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerSprintEvent";

    private PlayerSprint() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
