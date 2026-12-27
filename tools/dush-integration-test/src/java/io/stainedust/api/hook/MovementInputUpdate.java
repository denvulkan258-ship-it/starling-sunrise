package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Lends the local player's sampled [`MovementInput`] after sampling, before auto-jump and sprint decisions. Every listener sees the preceding listeners' edits. Change `event.input.move_vector` for local movement or `event.input.key_presses` for key handling and the flags sent to the server. Neither edit rewrites the other. Auto-jump can set the final jump flag. The sprint flag is a key press, not a switch for sprinting: vanilla eligibility, the sprint latch and double-tap still apply.
 */
@SideAnnotation(Side.CLIENT)
public interface MovementInputUpdate {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void movementInputUpdate(java.lang.Object input, CallbackInfo ci);
}