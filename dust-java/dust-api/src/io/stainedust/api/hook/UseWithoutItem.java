package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockBehaviour.useWithoutItem`: the captured state's empty-hand method, on the main hand of either logical side when the selected block-use result is `TryWithEmptyHand`, including from cancellation of the `Block` phase. `event.click.stack` still describes what the hand holds. `None` defers to the template; a supplied result replaces it. `Pass`, `Fail` and `TryWithEmptyHand` proceed to the item without retrying the empty method. Only `Success` predicts a swing; the client host allows reads and local effects. A disabled owner's subscribed interaction passes without running the block template.
 */
public final class UseWithoutItem {
    public static final String ID = "use_without_item";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:UseWithoutItemEvent";

    private UseWithoutItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
