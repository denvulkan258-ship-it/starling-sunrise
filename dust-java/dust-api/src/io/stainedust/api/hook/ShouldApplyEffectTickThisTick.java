package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `MobEffect.shouldApplyEffectTickThisTick` for this Part's effect. Each Part starts with `apply = false`; only that Part's answer decides whether its `apply_effect_tick` runs. `tick_count` is the remaining duration, or the holder's tick count for an infinite effect. For an effect declared by a `served_by` content package, its serving native host is the owning package (admitted without an extra dependency, and its Parts run first). Server only.
 */
public final class ShouldApplyEffectTickThisTick {
    public static final String ID = "should_apply_effect_tick_this_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "MobEffectPart";
    public static final String EVENT = "";

    private ShouldApplyEffectTickThisTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
