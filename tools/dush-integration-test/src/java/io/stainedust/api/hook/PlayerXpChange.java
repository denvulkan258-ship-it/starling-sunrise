package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's experience points are about to change through `Player.giveExperiencePoints` (NeoForge's `PlayerXpEvent.XpChange`): an orb pickup after mending, an advancement reward, or `/xp add ... points`. Change the signed `amount` (in points) or set `cancel` to give nothing. Experience bottles and furnaces make orbs, so they come through the orb path. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerXpChange {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerXpChange(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.String name, java.lang.Integer amount, java.lang.Boolean cancel, CallbackInfo ci);
}