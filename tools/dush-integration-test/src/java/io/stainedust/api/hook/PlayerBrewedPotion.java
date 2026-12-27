package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player took `stack` from a brewing stand bottle slot (`BrewingStandMenu.PotionSlot.onTake`): `player` is their UUID and `player_entity_id` their network id.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerBrewedPotion {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerBrewedPotion(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Object stack, CallbackInfo ci);
}