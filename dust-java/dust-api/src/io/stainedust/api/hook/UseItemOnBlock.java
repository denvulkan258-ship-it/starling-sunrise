package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `UseItemOnBlockEvent`: after a phase was chosen, before its Part or vanilla behaviour. Cancel skips that behaviour and returns `cancellation_result` (initially `TryWithEmptyHand`). In `ItemBeforeBlock`, `Pass` continues to the block, skipping the item's `on_item_use_first` Part; any result other than `Pass` ends the block interaction. A block-phase `TryWithEmptyHand` can still try the empty-hand behaviour. On a server-registered cauldron click, the client waits for block fallthrough before `ItemAfterBlock`; a consuming server item result doesn't skip this local phase. Other clicks can predict vanilla on a client without the mod; the server corrects it.
 */
public final class UseItemOnBlock {
    public static final String ID = "use_item_on_block";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:UseItemOnBlockEvent";

    private UseItemOnBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
