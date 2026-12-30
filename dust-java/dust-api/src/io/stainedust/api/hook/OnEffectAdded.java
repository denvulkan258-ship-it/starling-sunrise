package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `MobEffect.onEffectAdded`: called on the [`MobEffectPart`]s attached to the mod effect `effect` after `LivingEntity.addEffect` inserts an instance of `effect` onto `entity` that the entity did not already have (after attribute modifiers and the vanilla added sound, before `onEffectStarted`). Does not fire on reapplications, `forceAddEffect`, world load or client sync. The declaring package's parts run first, then dependent packages in dispatch and registration order. Server-side.
 */
public final class OnEffectAdded {
    public static final String ID = "on_effect_added";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "MobEffectPart";
    public static final String EVENT = "";

    private OnEffectAdded() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
