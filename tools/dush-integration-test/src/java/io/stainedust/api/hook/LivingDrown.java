package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An entity that can't breathe and has no air (`LivingDrownEvent`, posted from `LivingEntity.baseTick`), with vanilla's answers as the defaults: it drowns at -20 air, for 2 damage and 8 bubbles. Change `is_drowning`, `damage_amount` or `bubble_count`, or cancel to skip drowning this tick. Eight bubbles are the vanilla entity event; another positive count is sent as that many bubble particles, and none sends nothing. Asked on servers, for the entities `living_breathe` is; a water animal, axolotl or nautilus shows no bubbles, as in vanilla. It is given the loop `context` of the server that ticks the entity (its registries, settings and mod list), because it fires inside the tick's own air and damage update.
 */
@SideAnnotation(Side.SERVER)
public interface LivingDrown {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingDrown(java.lang.Integer entity, java.lang.String kind, java.lang.Boolean isdrowning, java.lang.Float damageamount, java.lang.Integer bubblecount, java.lang.Boolean cancel, CallbackInfo ci);
}