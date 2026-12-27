package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A living entity jumped (`LivingEvent.LivingJumpEvent`): `entity` of `kind` (`minecraft:player`, `minecraft:cow`...), and `velocity`, its motion in blocks per tick right after the jump. It is given the loop `context` of the side that ticks the entity (its registries, settings and mod list); it fires inside the tick's own jump, after the velocity write, so it takes no `Host`. It fires only when the jump power is above vanilla's 1.0E-5 threshold, as NeoForge's event does. Like NeoForge's event it cannot be cancelled; the velocity is read-only, and a write to `event.velocity` is not applied (change the jump's height with `living_jump_power`).
 */
@SideAnnotation(Side.BOTH)
public interface LivingJump {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void livingJump(java.lang.Integer entity, java.lang.String kind, java.lang.Object velocity, CallbackInfo ci);
}