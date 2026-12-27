package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, fire is about to be placed at `pos` by flint and steel, a fire charge, lava, lightning or fire spread. Set `player` is the acting server player when there is one. Set `cancel` to leave the position unchanged.
 */
@SideAnnotation(Side.SERVER)
public interface BlockIgnite {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockIgnite(java.lang.Object dimension, java.util.Optional<java.math.BigInteger> player, java.lang.Object pos, java.lang.String cause, java.lang.Boolean cancel, CallbackInfo ci);
}