package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An item cooldown is about to start for a server player. `item` is the item id and `ticks` its duration. The player's state is not swapped in. Set `cancel` to skip starting the cooldown. Server-side.
 */
public final class PlayerItemCooldown {
    public static final String ID = "player_item_cooldown";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerItemCooldownEvent";

    private PlayerItemCooldown() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
