package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A dying mob or player `entity` of `kind` is about to drop `original` points of experience; the vanilla conditions have been checked. `attacking_player` is the player who last hurt it, if any. Change `amount` (0 or less drops nothing), or set `cancel` to drop none. A sculk catalyst that takes the experience does not call this. As in NeoForge's `dropAllDeathLoot`, it fires after the loot rolls and just before `living_drops` hears the item list. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface LivingExperienceDrop {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingExperienceDrop(java.lang.Integer entity, java.lang.String kind, java.util.Optional<java.math.BigInteger> attackingplayer, java.lang.Integer original, java.lang.Integer amount, java.lang.Boolean cancel, CallbackInfo ci);
}