package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `MobEffectEvent.Added`, vanilla's `LivingEntity.addEffect`: fired for every eligible effect (vanilla and mod) after `canBeAffected` / `mob_effect_applicable` accepts it and before `entity`'s active effects are mutated. `old_effect` is the existing active instance of the same effect, if any; `new_effect` is the incoming instance being applied; `source` is the entity that caused the effect, when known. Fires on first insertion, reapplications and unchanged updates alike; does not fire on `forceAddEffect`, world load or client sync, and is not cancellable. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MobEffectAdded {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void mobEffectAdded(java.lang.Object entity, java.util.Optional<java.lang.Object> oldeffect, java.lang.Object neweffect, java.util.Optional<java.lang.Object> source, CallbackInfo ci);
}