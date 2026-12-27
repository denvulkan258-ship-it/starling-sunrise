package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Runs on the server once for the placed block, after vanilla's `Block.setPlacedBy` work and before `ItemPart::on_block_placed_by` for a block-item placement. `state` is the placed block's state, read before the game-level steps that can remove it (such as a wither pattern). `stack` is the original, read-only stack before consumption, or `None` if no stack was supplied. `placer` is `None` for a dispenser or for code placement. `LevelRef::set_placed_by` also reaches this part, without firing the item notice. Writes through the `ServerHost` participate in the current transaction, if one is open.
 */
@SideAnnotation(Side.SERVER)
public interface SetPlacedBy {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void setPlacedBy(java.lang.Object level, java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> placer, java.util.Optional<java.lang.Object> stack, CallbackInfo ci);
}