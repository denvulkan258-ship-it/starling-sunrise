package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The player's crouch edge backoff (`Player.maybeBackOffFromEdge`) asks whether the player is staying on the ground surface (`Player.isStayingOnGroundSurface`, vanilla: the shift key is down). `entity` is the player's id; a mod may change `staying`, so a mod can make the player hold to an edge without crouching, or walk off while crouching. Fires on both sides, on the client's replayed ticks too, with the loop `context` of the side that ticks the player (its registries, settings and mod list): register the mod on both, and keep the listener a pure function of its inputs so prediction and the server agree. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
public final class PlayerStaysOnGroundSurface {
    public static final String ID = "player_stays_on_ground_surface";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerStaysOnGroundSurface() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
