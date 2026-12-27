package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player stopped spectating `entity_id`, after their camera returned to the player.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerStopSpectatingEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerStopSpectatingEntity(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, CallbackInfo ci);
}