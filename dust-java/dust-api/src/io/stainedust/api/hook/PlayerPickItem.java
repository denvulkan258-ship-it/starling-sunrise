package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player picked an item from a block or entity, before it enters the hotbar. `pos` is zero for an entity; `entity_id` is zero for a block. The player's state is swapped in. Set `cancel` to leave the inventory and client unchanged.
 */
public final class PlayerPickItem {
    public static final String ID = "player_pick_item";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerPickItemEvent";

    private PlayerPickItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
