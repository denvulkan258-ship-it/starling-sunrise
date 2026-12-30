package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `MobEffectEvent.Added`, vanilla's `LivingEntity.addEffect`: fired for every eligible effect (vanilla and mod) after `canBeAffected` / `mob_effect_applicable` accepts it and before `entity`'s active effects are mutated. `old_effect` is the existing active instance of the same effect, if any; `new_effect` is the incoming instance being applied; `source` is the entity that caused the effect, when known. Fires on first insertion, reapplications and unchanged updates alike; does not fire on `forceAddEffect`, world load or client sync, and is not cancellable. Server-side.
 */
public final class MobEffectAdded {
    public static final String ID = "mob_effect_added";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MobEffectAddedEvent";

    private MobEffectAdded() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
