package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A grindstone at `pos` made its result after its inputs changed, for the server player `player` (UUID) and `player_entity_id` (`GrindstoneEvent.OnPlaceItem`, matching NeoForge `CommonHooks.onGrindstoneChange` in `GrindstoneMenu.createResult`), including the three input notifications of an accepted take: `inputs` lends the input stacks and vanilla result. Runs inline without a decided-action transaction or rollback on cancel. Cancellation is checked before converting `edits.output` and clears slot 2 without rolling back listener writes. Otherwise leave `edits.output` at `None` to keep vanilla's result and experience, or set a replacement stack and its `edits.xp` (any negative value falls through to vanilla's experience roll; nonnegative values set the award). An invalid replacement stack is logged and ignored, keeping vanilla's result. A panicking listener is caught and leaves vanilla's result. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface GrindstonePlace {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void grindstonePlace(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Object pos, java.lang.Object inputs, java.lang.Object edits, java.lang.Boolean cancel, CallbackInfo ci);
}