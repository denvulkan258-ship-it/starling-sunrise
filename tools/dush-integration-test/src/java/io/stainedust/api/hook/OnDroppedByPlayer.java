package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IItemExtension.onDroppedByPlayer`: `player` (the acting player's handle) pressed the drop key on `stack`, the whole selected stack before anything leaves it; `all` is true when the whole stack goes, false for one item (`ServerPlayer.drop(boolean)`). Set `canceled` and the stack stays in the slot: nothing is taken out, no item entity is made, no drop statistic is awarded and `item_toss` does not fire; a server's player is sent the slot back, undoing their predicted drop. Not asked for a menu's throw, nor for a spectator (who drops nothing). Only the `ItemPart`s attached to `stack`'s item are asked: an item with none costs one table lookup. Server-side, with a read-only `Host`.
 */
@SideAnnotation(Side.SERVER)
public interface OnDroppedByPlayer {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void onDroppedByPlayer(java.lang.Object player, java.lang.Object stack, java.lang.Boolean all, java.lang.Boolean canceled, CallbackInfo ci);
}