package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IItemExtension.onDroppedByPlayer`: `player` (the acting player's handle) pressed the drop key on `stack`, the whole selected stack before anything leaves it; `all` is true when the whole stack goes, false for one item (`ServerPlayer.drop(boolean)`). Set `canceled` and the stack stays in the slot: nothing is taken out, no item entity is made, no drop statistic is awarded and `item_toss` does not fire; a server's player is sent the slot back, undoing their predicted drop. Not asked for a menu's throw, nor for a spectator (who drops nothing). Only the `ItemPart`s attached to `stack`'s item are asked: an item with none costs one table lookup. Server-side, with a read-only `Host`.
 */
public final class OnDroppedByPlayer {
    public static final String ID = "on_dropped_by_player";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:OnDroppedByPlayerEvent";

    private OnDroppedByPlayer() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
