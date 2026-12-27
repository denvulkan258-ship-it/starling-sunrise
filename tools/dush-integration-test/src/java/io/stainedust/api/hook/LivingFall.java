package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A living entity is about to handle a fall (`LivingFallEvent`). Mods may change the distance and damage multiplier, or cancel fall handling. It is given the loop `context` of the side that ticks the entity (its registries, settings and mod list); it fires inside the tick's own landing, before its damage and block effects, so it takes no `Host`.
 */
@SideAnnotation(Side.BOTH)
public interface LivingFall {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingFall(java.lang.Integer entity, java.lang.String kind, java.lang.Double distance, java.lang.Float multiplier, java.lang.Boolean cancel, CallbackInfo ci);
}