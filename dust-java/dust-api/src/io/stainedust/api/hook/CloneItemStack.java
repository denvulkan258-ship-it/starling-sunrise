package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IBlockExtension.getCloneItemStack`, asked by `ServerGamePacketListenerImpl.handlePickItemFromBlock` on the server. `player` is the requesting player, available for reads through the Host. `include_data` is true for a creative player picking with Ctrl. The request carries no client hit face. Leave `stack` unset to keep the game's item. Creative breaking, such as a beehive's `playerWillDestroy`, does not ask this query.
 */
public final class CloneItemStack {
    public static final String ID = "clone_item_stack";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:CloneItemStackEvent";

    private CloneItemStack() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
