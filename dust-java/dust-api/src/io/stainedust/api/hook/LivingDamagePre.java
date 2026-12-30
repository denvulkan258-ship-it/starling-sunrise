package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `LivingDamageEvent.Pre`: `LivingEntity.actuallyHurt` of entity `entity` of type `kind` (`minecraft:player`, `minecraft:zombie`) by `source` (named as `native_living_incoming_damage` names it) has taken armor and magic, and the absorption hearts are next: `container` is a live mutable borrow of the hit's damage container; it holds the damage it started with, what it is now (`new_damage`, which may be 0) and each reduction so far (armor, enchantments, mob effects). Change its `new_damage` to change what is inflicted before absorption, not what `lastHurt` remembers for the cooldown. Set its post-attack invulnerability ticks to change the cooldown itself, or use `add_reduction_modifier` for subsequent stages (such as `Reduction::Absorption`). The setters refuse negative damage, NaN damage and negative ticks without changing the hit. Pre fires for players, mobs and the ender dragon; a wolf whose armor takes the hit and armor stands do not fire it. The host is the hit's (`HitHost`): its blocks, random and own attachments, level sounds, and the own random of the entities the hit lends; the hurt entity is in the middle of its hit.
 */
public final class LivingDamagePre {
    public static final String ID = "living_damage_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 5;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingDamagePreEvent";

    private LivingDamagePre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
