package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `UseItemOnBlockEvent`: after a phase was chosen, before its Part or vanilla behaviour. Cancel skips that behaviour and returns `cancellation_result` (initially `TryWithEmptyHand`). In `ItemBeforeBlock`, `Pass` continues to the block, skipping the item's `on_item_use_first` Part; any result other than `Pass` ends the block interaction. A block-phase `TryWithEmptyHand` can still try the empty-hand behaviour. On a server-registered cauldron click, the client waits for block fallthrough before `ItemAfterBlock`; a consuming server item result doesn't skip this local phase. Other clicks can predict vanilla on a client without the mod; the server corrects it.
 */
@SideAnnotation(Side.BOTH)
public interface UseItemOnBlock {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void useItemOnBlock(java.lang.Object click, java.lang.Object phase, java.lang.Object cancellationresult, java.lang.Boolean canceled, CallbackInfo ci);
}