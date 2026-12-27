package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The mouse sensitivity and cinematic camera option a grabbed player's mouse turn reads this frame (`MouseHandler.turnPlayer`). Change either for this turn only; the options are unchanged. Client-side. This shapes how far the mouse turns the view; `player_turn` adjusts the relative `Entity.turn` delta across all look devices (mouse, controller and keyboard), and `ClientHost::set_local_rotation` sets the view directly. All three meet in the same angles the tick's move packet sends.
 */
@SideAnnotation(Side.CLIENT)
public interface CalculatePlayerTurn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void calculatePlayerTurn(java.lang.Integer playerentityid, java.math.BigInteger playeruuid, java.lang.Double mousesensitivity, java.lang.Boolean cinematiccameraenabled, CallbackInfo ci);
}