package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Runs on the server once for the placed block, after vanilla's `Block.setPlacedBy` work and before `ItemPart::on_block_placed_by` for a block-item placement. `state` is the placed block's state, read before the game-level steps that can remove it (such as a wither pattern). `stack` is the original, read-only stack before consumption, or `None` if no stack was supplied. `placer` is `None` for a dispenser or for code placement. `LevelRef::set_placed_by` also reaches this part, without firing the item notice. Writes through the `ServerHost` participate in the current transaction, if one is open.
 */
public final class SetPlacedBy {
    public static final String ID = "set_placed_by";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:SetPlacedByEvent";

    private SetPlacedBy() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
