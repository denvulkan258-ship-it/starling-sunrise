package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player started spectating `entity_id`, after their camera moved to it (`ServerPlayer.setCamera` with a new target: a spectator's click or `/spectate`) and their client was told. Heard once per change of target, not again while the camera follows it. The mirror of `player_stop_spectating_entity`.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerStartSpectatingEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerStartSpectatingEntity(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, CallbackInfo ci);
}