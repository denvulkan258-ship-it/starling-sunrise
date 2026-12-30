package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Asked on the client before a non-air state's destruction debris. `state` is the destroyed state, not what the client now sees at `pos`; an invisible state can still be asked. Return `Flow::Cancel` to replace or omit the burst, or `Flow::Continue` for the normal burst (even if the state normally suppresses terrain particles). The break sound is independent. `random` is the client level's random.
 */
public final class AddDestroyEffects {
    public static final String ID = "add_destroy_effects";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:AddDestroyEffectsEvent";

    private AddDestroyEffects() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
