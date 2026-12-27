package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register cauldron item interactions, by exact item or by item tag, on both sides before snapshot publication. Vanilla dye tags take precedence, then item tags in registration order, then exact items; registering the same key again overwrites the entry in place. Registered callbacks run on the server through [`Interaction::interact`]. A panic or phase refusal discards that listener's entries, including queued registrations to all dispatchers, before the next listener runs.
 */
@SideAnnotation(Side.BOTH)
public interface RegisterCauldronInteraction {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerCauldronInteraction(java.lang.Object interactions, CallbackInfo ci);
}