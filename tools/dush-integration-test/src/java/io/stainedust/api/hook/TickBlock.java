package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An authoritative server's `ServerLevel.tickBlock` is about to run a due scheduled tick of the block `state` at `pos` (`BlockState.tick`): the block is still the one the tick was scheduled for. Change the block with `LevelWriteHost::set_block_property` and set `handled` to skip the block's own tick; a block changed without `handled` takes its own tick as it is now, if it is still the tick's block. If the block's owner subscribes and is disabled, the occurrence is held before dispatch, including for any enabled Parts attached to the block. Once re-enabled, the held occurrence is dispatched once with its original deadline, priority and order.
 */
@SideAnnotation(Side.SERVER)
public interface TickBlock {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void tickBlock(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Boolean handled, java.lang.Object ticks, CallbackInfo ci);
}