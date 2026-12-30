package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IItemExtension.onItemUseFirst`: the held item's first say on a click on a block, on both logical sides, after `use_item_on_block` (`ItemBeforeBlock`) let it through and before the block's own `useItemOn`. `None` defers; `Pass` goes on to the block. Any other result skips the block and the item's `useOn`. Only `Success` swings on the client. A client answer changes prediction, not the authoritative request; its host allows reads and local effects.
 */
public final class OnItemUseFirst {
    public static final String ID = "on_item_use_first";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:OnItemUseFirstEvent";

    private OnItemUseFirst() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
