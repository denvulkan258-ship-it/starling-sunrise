package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, a piston's move destroys the block `state` at `pos` (`IBlockExtension.onDestroyedByPushReaction`), `direction` the way the blocks move and `fluid` the fluid state the cell holds. It is heard in `PistonBaseBlock.moveBlocks` after the block dropped its resources and while it is still in its cell, before the cell becomes air. The removal still happens: a write to `pos` is overwritten, and so is a write to any other cell of the move (the other destroyed cells, the pushed blocks and the cells they move into, the arm), since the pushed blocks were read before the destroy loop. Writes elsewhere stay; `ticks` is the move's, so scheduled ticks stay too. A cancelled move (`piston_pre`) and a client's replay of the move are not heard. A panicking part is contained. With no part attached to the state, the cost is one table lookup per destroyed block. Diverges from upstream: new hook; the removal is not replaceable here.
 */
@SideAnnotation(Side.SERVER)
public interface OnDestroyedByPushReaction {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onDestroyedByPushReaction(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object direction, java.lang.Object fluid, java.lang.Object ticks, CallbackInfo ci);
}