package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Replace `IEntityExtension.canStartSwimming` for the player being simulated. `Entry` is asked of a sprinting player who isn't already swimming or flying, before excluding passengers. `ShallowWater` is asked in local sprint eligibility when the vanilla shallow-water clause is false but the body touches a swimmable fluid; a `false` answer then means shallow. The first `Some(true)` or `Some(false)` wins. If no listener answers, Sunrise uses vanilla's saved-eye and feet-cell entry checks, or the ordinary vanilla shallow-water result. This does not change the player's fluid samples, flight or existing swim. Declare `side = "both"` and install the mod on both sides. Base the answer on facts available to both sides that tick; the server remains authoritative for position.
 */
public final class CanStartSwimming {
    public static final String ID = "can_start_swimming";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 1;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private CanStartSwimming() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
