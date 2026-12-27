package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player is about to travel through an End gateway at `gateway`. Set `cancel` to leave them at the entrance; the gateway is not consumed and its cooldown does not start. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerTeleportEndGateway {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerTeleportEndGateway(java.math.BigInteger player, java.lang.String name, java.lang.Object gateway, java.lang.Boolean cancel, CallbackInfo ci);
}