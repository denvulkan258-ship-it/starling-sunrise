package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player's destroy speed for the block at `pos` may be changed or canceled. A client without this mod predicts vanilla destroy speed; the server remains authoritative and corrects the resulting block-breaking progress.
 */
@SideAnnotation(Side.BOTH)
public interface PlayerBreakSpeed {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerBreakSpeed(java.lang.Integer player, java.lang.Object pos, java.lang.Integer state, java.lang.Float originalspeed, java.lang.Float newspeed, java.lang.Boolean canceled, CallbackInfo ci);
}