package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Armor is about to take durability damage from a hit (NeoForge's `ArmorHurtEvent`, vanilla's `LivingEntity.doHurtEquipment`): once per hit, for the pieces that would wear, and first for the helmet alone when a falling block hits a player (`hurtHelmet`). `entity` is the wearer's entity id, `player` its UUID (None for a mob), `kind` its type and `source` the hit's damage type (`causing` and `direct` are 0: the hit does not carry them here). Each entry has its `slot`, the `stack`, the `damage` vanilla worked out and a `new_damage` a mod may change (0 for none; Unbreaking is applied after). Canceling means no armor damage. A server player's `feet`, `legs`, `chest` and `head`; a mob's `body` (a horse's armor). Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ArmorHurt {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void armorHurt(java.util.Optional<java.math.BigInteger> player, java.lang.Integer entity, java.lang.String kind, java.lang.Object source, java.util.List<java.lang.Object> entries, java.lang.Boolean cancel, CallbackInfo ci);
}