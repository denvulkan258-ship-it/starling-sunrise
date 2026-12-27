package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `LivingEntity.getProjectile(weapon)` (NeoForge's `LivingGetProjectileEvent`) for a player (`player` and `name`) or a mob (`entity`, `kind`): a skeleton or illusioner's shot, or the crossbow load of a pillager or piglin. `projectile` is the vanilla ammunition; replace it to choose another. A replaced stack is not taken from the inventory.
 */
@SideAnnotation(Side.BOTH)
public interface LivingGetProjectile {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void livingGetProjectile(java.util.Optional<java.math.BigInteger> player, java.lang.String name, java.util.Optional<java.lang.Integer> entity, java.lang.String kind, java.lang.Object weapon, java.util.Optional<java.lang.Object> projectile, CallbackInfo ci);
}