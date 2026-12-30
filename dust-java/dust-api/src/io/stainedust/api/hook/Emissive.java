package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register emissive overlay sprite pairs (`EmissiveSpriteRegistration`) at client startup and on every resource reload, before terrain baking finishes. Call `event.register(pair)` with typed base and overlay `Identifier`s; per-pixel alpha in the overlay marks full-bright material over the base sprite without illuminating surrounding blocks or changing gameplay light. Resolved pairs stay bound to the loaded render-asset generation until the next reload and share the GPU emissive uniform table with OptiFine overlays.
 */
public final class Emissive {
    public static final String ID = "emissive";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EmissiveEvent";

    private Emissive() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
