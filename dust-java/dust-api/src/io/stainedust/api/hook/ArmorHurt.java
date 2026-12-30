package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Armor is about to take durability damage from a hit (NeoForge's `ArmorHurtEvent`, vanilla's `LivingEntity.doHurtEquipment`): once per hit, for the pieces that would wear, and first for the helmet alone when a falling block hits a player (`hurtHelmet`). `entity` is the wearer's entity id, `player` its UUID (None for a mob), `kind` its type and `source` the hit's damage type (`causing` and `direct` are 0: the hit does not carry them here). Each entry has its `slot`, the `stack`, the `damage` vanilla worked out and a `new_damage` a mod may change (0 for none; Unbreaking is applied after). Canceling means no armor damage. A server player's `feet`, `legs`, `chest` and `head`; a mob's `body` (a horse's armor). Server-side.
 */
public final class ArmorHurt {
    public static final String ID = "armor_hurt";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ArmorHurtEvent";

    private ArmorHurt() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
