package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `LivingEntityUseItemEvent.Stop`: `entity` lets go of `stack` in `hand` before its use ran its time (`LivingEntity.releaseUsingItem`: the use button let go, a screen opened), `duration` the ticks left. Set `canceled` to skip the item's release (a bow doesn't shoot, a spyglass makes no sound, `release_using` isn't called); the use stops anyway. Not when the hand changed item, which stops the use without a release. Both sides, as `living_entity_use_item_tick`.
 */
public final class LivingEntityUseItemStop {
    public static final String ID = "living_entity_use_item_stop";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingEntityUseItemStopEvent";

    private LivingEntityUseItemStop() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
