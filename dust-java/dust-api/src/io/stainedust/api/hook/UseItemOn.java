package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockBehaviour.useItemOn`: the block's own behaviour, with the held item, on either hand and both logical sides, after the `Block` phase. `None` defers to the template; `TryWithEmptyHand` selects `useWithoutItem` on the main hand, and `Pass` or `Fail` lets the item try its `useOn`. `Success` predicts a swing; `SuccessServer` and `Consume` do not. The client host allows reads and local effects, not server writes. A disabled owner's subscribed interaction passes without running the block template.
 */
public final class UseItemOn {
    public static final String ID = "use_item_on";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:UseItemOnEvent";

    private UseItemOn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
