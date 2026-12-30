package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register loading-screen factories once at client startup (NeoForge's `RegisterDimensionTransitionScreenEvent`). Each mod receives an empty batch. Conditional pairs take priority over incoming, then outgoing. The first valid factory for a key wins. Unmatched travel, login and death use vanilla for a new screen. The client keeps whichever presentation is already open on an in-place load update.
 */
public final class RegisterDimensionTransitionScreen {
    public static final String ID = "register_dimension_transition_screen";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterDimensionTransitionScreenEvent";

    private RegisterDimensionTransitionScreen() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
