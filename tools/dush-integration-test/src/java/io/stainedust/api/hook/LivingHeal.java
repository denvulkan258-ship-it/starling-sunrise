package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A living entity is about to heal (NeoForge's `LivingHealEvent`, posted at the start of `LivingEntity.heal`, which in vanilla 26.3 adds the amount through `setHealth` when `getHealth` is above 0). Mods may change the amount or cancel. `entity` identifies the affected entity, and `healed` lends it read-only ([`LivingView`], `LivingHealEvent.getEntity`): its health before the heal, its effects, attributes and held stacks as they are at this call, read through the same functions as the [`LivingRef`](crate::LivingRef) reads. It is given the loop `context` of the side that ticks the entity (its registries, settings and mod list), because it fires inside the tick's own health update, where a deferred call would reorder vanilla's effects; there is no host, so `healed` reads no attachments. The game fires it only for an entity of an open world, which the view names.
 */
@SideAnnotation(Side.BOTH)
public interface LivingHeal {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingHeal(java.lang.Integer entity, java.lang.Object healed, java.lang.Float amount, java.lang.Boolean cancel, CallbackInfo ci);
}