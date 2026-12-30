package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Asked on the client for the non-air, visible block being hit, after its optional hit sound and before any outline sampling. Return `Flow::Cancel` to replace or omit the crumb, or `Flow::Continue` for the normal crumb (even if the state normally suppresses terrain particles). The supplied face is the one being hit. `random` is the level's random, also used by a call to `LevelRef::add_breaking_particles` during this callback.
 */
public final class AddHitEffects {
    public static final String ID = "add_hit_effects";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:AddHitEffectsEvent";

    private AddHitEffects() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
