package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `LivingEntity.getProjectile(weapon)` (NeoForge's `LivingGetProjectileEvent`) for a player (`player` and `name`) or a mob (`entity`, `kind`): a skeleton or illusioner's shot, or the crossbow load of a pillager or piglin. `projectile` is the vanilla ammunition; replace it to choose another. A replaced stack is not taken from the inventory.
 */
public final class LivingGetProjectile {
    public static final String ID = "living_get_projectile";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingGetProjectileEvent";

    private LivingGetProjectile() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
