package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The player's item was used up or broke. `original` is the complete stack before the use or durability loss, including count, damage and components. `hand` is the hand it was in, or None for worn equipment and ammunition consumed from the inventory. `player` and `player_entity_id` identify the acting player, including the local host. Listen only, after consumption or the break has applied and before a use remainder is installed. A mining break notifies after block drops. Both sides hear their own actions; the client does not report a break inferred from an equipment status packet. Partial consumption, refused actions and creative use that preserves the stack do not fire.
 */
public final class PlayerDestroyItem {
    public static final String ID = "player_destroy_item";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerDestroyItemEvent";

    private PlayerDestroyItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
