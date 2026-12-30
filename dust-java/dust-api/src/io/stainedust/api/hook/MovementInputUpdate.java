package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Lends the local player's sampled [`MovementInput`] after sampling, before auto-jump and sprint decisions. Every listener sees the preceding listeners' edits. Change `event.input.move_vector` for local movement or `event.input.key_presses` for key handling and the flags sent to the server. Neither edit rewrites the other. Auto-jump can set the final jump flag. The sprint flag is a key press, not a switch for sprinting: vanilla eligibility, the sprint latch and double-tap still apply.
 */
public final class MovementInputUpdate {
    public static final String ID = "movement_input_update";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MovementInputUpdateEvent";

    private MovementInputUpdate() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
