package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The redstone signal the block `state` at `pos` gives on its `face`, the side that touches the block reading it: `BlockState.getDirectSignal` when `direct` (what passes through a block it touches, as a lever's does), else `getSignal`. `signal` holds vanilla's answer: change it when the block is yours (0 to 15; anything else is clamped). Asked very often, from inside the level's update, so answer from your own state: check the block first, and don't read or change the world here. When the answer changes, and once the block is placed, call `level.update_neighbors(host, pos, state, NeighbourUpdate::Neighbours)`. Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface BlockSignal {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockSignal(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object face, java.lang.Boolean direct, java.lang.Integer signal, CallbackInfo ci);
}