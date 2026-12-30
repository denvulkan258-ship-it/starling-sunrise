package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockItemExtension.onBlockPlacedBy`: the selected block has been placed, its final block state and the original item's block-entity data applied, and `Block.setPlacedBy` completed (including companion blocks). Runs once, at the primary position, before the item's placement sound, game event, placement trigger and stack consumption. `state` is the live block state after the callback, which can have changed the block or run its own effects. `stack` is the pre-shrink stack; `placer` is the placing player, or None for a dispenser. `level` is the level the block was placed in. `face` and `click` are the placement context's clicked face and world-space hit point. Failed, refused and canceled placements never notify, nor do successful writes that leave a different block at the primary position. Only Parts attached to the original item hear this server notice.
 */
public final class OnBlockPlacedBy {
    public static final String ID = "on_block_placed_by";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:OnBlockPlacedByEvent";

    private OnBlockPlacedBy() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
