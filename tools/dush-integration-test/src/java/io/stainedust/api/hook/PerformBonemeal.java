package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BonemealableBlock.performBonemeal` for a block that answered `is_valid_bonemeal_target` and whose `is_bonemeal_success` said yes: grow it here, `state` its state at `pos`. The meal is used up either way. Change the block with `LevelWriteHost::set_block_property`, and schedule with `LevelTicksHost::schedule_block_tick`. Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface PerformBonemeal {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void performBonemeal(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object ticks, CallbackInfo ci);
}