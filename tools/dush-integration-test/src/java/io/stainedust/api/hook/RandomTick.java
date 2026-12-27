package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An authoritative server's `ServerLevel.tickChunk` is about to random-tick the block `state` at `pos` (`BlockState.randomTick`): only blocks that tick randomly, a mod's as its vanilla template block does. Bone meal's random ticks (`StemBlock.performBonemeal`) don't fire it. Change the block with `LevelWriteHost::set_block_property` and set `handled` to skip the block's own random tick (a mod crop growing its own way); a block changed without `handled` takes its own random tick as it is now, if it still ticks randomly. Lava's fluid random tick runs either way. Its disabled owner's subscribed Part keeps the block inert instead of running the template tick.
 */
@SideAnnotation(Side.SERVER)
public interface RandomTick {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void randomTick(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Boolean handled, java.lang.Object ticks, CallbackInfo ci);
}