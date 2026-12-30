package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register cauldron item interactions, by exact item or by item tag, on both sides before snapshot publication. Vanilla dye tags take precedence, then item tags in registration order, then exact items; registering the same key again overwrites the entry in place. Registered callbacks run on the server through [`Interaction::interact`]. A panic or phase refusal discards that listener's entries, including queued registrations to all dispatchers, before the next listener runs.
 */
public final class RegisterCauldronInteraction {
    public static final String ID = "register_cauldron_interaction";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterCauldronInteractionEvent";

    private RegisterCauldronInteraction() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
