package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IItemExtension.onItemUseFirst`: the held item's first say on a click on a block, on both logical sides, after `use_item_on_block` (`ItemBeforeBlock`) let it through and before the block's own `useItemOn`. `None` defers; `Pass` goes on to the block. Any other result skips the block and the item's `useOn`. Only `Success` swings on the client. A client answer changes prediction, not the authoritative request; its host allows reads and local effects.
 */
@SideAnnotation(Side.BOTH)
public interface OnItemUseFirst {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void onItemUseFirst(java.lang.Object stack, java.lang.Object click, java.util.Optional<java.lang.Object> answer, CallbackInfo ci);
}