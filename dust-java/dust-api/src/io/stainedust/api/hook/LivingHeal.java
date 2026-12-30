package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A living entity is about to heal (NeoForge's `LivingHealEvent`, posted at the start of `LivingEntity.heal`, which in vanilla 26.3 adds the amount through `setHealth` when `getHealth` is above 0). Mods may change the amount or cancel. `entity` identifies the affected entity, and `healed` lends it read-only ([`LivingView`], `LivingHealEvent.getEntity`): its health before the heal, its effects, attributes and held stacks as they are at this call, read through the same functions as the [`LivingRef`](crate::LivingRef) reads. It is given the loop `context` of the side that ticks the entity (its registries, settings and mod list), because it fires inside the tick's own health update, where a deferred call would reorder vanilla's effects; there is no host, so `healed` reads no attachments. The game fires it only for an entity of an open world, which the view names.
 */
public final class LivingHeal {
    public static final String ID = "living_heal";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingHealEvent";

    private LivingHeal() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
