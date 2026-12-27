package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Replace `IEntityExtension.canStartSwimming` for the player being simulated. `Entry` is asked of a sprinting player who isn't already swimming or flying, before excluding passengers. `ShallowWater` is asked in local sprint eligibility when the vanilla shallow-water clause is false but the body touches a swimmable fluid; a `false` answer then means shallow. The first `Some(true)` or `Some(false)` wins. If no listener answers, Sunrise uses vanilla's saved-eye and feet-cell entry checks, or the ordinary vanilla shallow-water result. This does not change the player's fluid samples, flight or existing swim. Declare `side = "both"` and install the mod on both sides. Base the answer on facts available to both sides that tick; the server remains authoritative for position.
 */
@SideAnnotation(Side.BOTH)
public interface CanStartSwimming {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void canStartSwimming(java.lang.Object player, java.lang.Object side, java.lang.Object check, java.util.Optional<java.lang.Boolean> canstartswimming, CallbackInfo ci);
}