package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player put a plant into a flower pot, after the potted block state was stored and the item consumed. `plant` is the item id and `pos` the pot position. Server-side.
 */
public final class PlayerFlowerPotManipulate {
    public static final String ID = "player_flower_pot_manipulate";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerFlowerPotManipulateEvent";

    private PlayerFlowerPotManipulate() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
