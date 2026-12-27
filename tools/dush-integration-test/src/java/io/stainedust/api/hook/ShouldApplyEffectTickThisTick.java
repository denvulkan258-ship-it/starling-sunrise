package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `MobEffect.shouldApplyEffectTickThisTick` for this Part's effect. Each Part starts with `apply = false`; only that Part's answer decides whether its `apply_effect_tick` runs. `tick_count` is the remaining duration, or the holder's tick count for an infinite effect. For an effect declared by a `served_by` content package, its serving native host is the owning package (admitted without an extra dependency, and its Parts run first). Server only.
 */
@SideAnnotation(Side.SERVER)
public interface ShouldApplyEffectTickThisTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void shouldApplyEffectTickThisTick(java.lang.Object effect, java.lang.Integer tickcount, java.lang.Integer amplifier, java.lang.Boolean apply, java.lang.Object makecall, CallbackInfo ci);
}