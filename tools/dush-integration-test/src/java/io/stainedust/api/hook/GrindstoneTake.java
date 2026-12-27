package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The server player `player` (UUID) and `player_entity_id` took a grindstone's result at `pos` (`GrindstoneEvent.OnTakeItem`, matching NeoForge `CommonHooks.onGrindstoneTake` in `GrindstoneMenu.java.patch`): `inputs` lends the pre-take stacks. Runs inline after the click has taken the result, without a decided-action transaction or click rollback. `edits.xp` starts at the resolved experience (`>= 0`, from `grindstone_place` or vanilla's pre-rolled award); non-positive values (`<= 0`) spawn 0 orbs while still firing level event 1042 and replacing the inputs. Replacing each slot and finally notifying the input container each run `grindstone_place`. This completes before the click drops its taken stack or checks for another result. Use `edits.new_top` and `edits.new_bottom` to leave items in the input slots (invalid stacks are logged and ignored as empty slots). Set `cancelled` to skip experience, level event 1042 and input replacement; cancel is checked before converting remainders and does not undo the click or listener writes. A panicking listener is caught and completes the take with the initial experience and cleared inputs. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface GrindstoneTake {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void grindstoneTake(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Object pos, java.lang.Object inputs, java.lang.Object edits, java.lang.Boolean cancel, CallbackInfo ci);
}