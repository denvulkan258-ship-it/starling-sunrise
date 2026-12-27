package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A living entity's movement speed (`LivingEntity.getSpeed`) is about to drive its travel on the ground and through fluids. `entity` is its id and `kind` its type; a mod may change `speed`. `living` lends the entity read-only ([`LivingView`]): its effects, attributes and held stacks as they are at this call, read through the same functions as the [`LivingRef`](crate::LivingRef) reads, so an effect added or removed earlier in the same tick is what it reads; the game fires it only for an entity of an open world. Fires on both sides, on the client's replayed ticks too, with the loop `context` of the side that ticks the entity (its registries, settings and mod list): register the mod on both, and keep the listener a pure function of its inputs so prediction and the server agree. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.BOTH)
public interface LivingSpeed {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void livingSpeed(java.lang.Integer entity, java.lang.String kind, java.lang.Object living, java.lang.Float speed, CallbackInfo ci);
}