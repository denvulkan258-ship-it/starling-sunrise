package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Relative turn delta about to be applied to the local player (`Entity.turn`), in `Entity.turn` units where `1.0` equals `0.15` degrees (`x` is yaw, `y` is pitch). Fires on the client for every relative look source that turns the player (mouse after `calculate_player_turn`, controller stick, arrow keys and control-socket `turn`), skipping direct `ClientHost::set_local_rotation`. Edit `x` and `y` to scale or adjust the turn; an axis whose `(delta as f32) * 0.15` is not finite logs a warning and keeps its original delta.
 */
@SideAnnotation(Side.CLIENT)
public interface PlayerTurn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerTurn(java.lang.Integer playerentityid, java.math.BigInteger playeruuid, java.lang.Double x, java.lang.Double y, CallbackInfo ci);
}