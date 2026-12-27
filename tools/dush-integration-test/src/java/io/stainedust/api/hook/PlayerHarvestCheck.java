package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player's ability to harvest the block at `pos` may be changed.
 */
@SideAnnotation(Side.BOTH)
public interface PlayerHarvestCheck {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void playerHarvestCheck(java.lang.Integer player, java.lang.Object pos, java.lang.Integer state, java.lang.Boolean canharvest, CallbackInfo ci);
}