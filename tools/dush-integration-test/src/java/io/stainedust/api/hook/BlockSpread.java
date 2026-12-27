package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, a fluid flows or fire spreads from `from` into `to` (`kind` is `fluid` or `fire`): `FlowingFluid.spreadTo`, and `FireBlock.tick` setting fire to `to` or burning it (`checkBurnOut`). Set `canceled` to leave the block at `to` as it is. Fluids ask on every flow: answer fast.
 */
@SideAnnotation(Side.SERVER)
public interface BlockSpread {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockSpread(java.lang.Object dimension, java.lang.String kind, java.lang.Object from, java.lang.Object to, java.lang.Boolean canceled, CallbackInfo ci);
}