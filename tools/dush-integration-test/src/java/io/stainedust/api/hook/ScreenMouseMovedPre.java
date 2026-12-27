package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The pointer moved over the open screen (vanilla's `Screen.mouseMoved`, called by `MouseHandler.handleAccumulatedMovement` for every movement, whether or not a button is held, and before `Screen.mouseDragged`). NeoForge's `ScreenEvent` has no event for it, so this hook has no NeoForge name. `screen.mouse` is the new GUI position and `delta` its movement in GUI pixels, as `screen_mouse_dragged_pre` gives them. It fires first: with a button held, `screen_mouse_dragged_pre` follows for the same move. Cancel keeps the new cursor position and skips the rest of this move: the drag hook and the screen's drag handlers do not run (Sunrise's screens do no other work per move; hover is read from the cursor when the screen draws). Same receiving screens as `screen_mouse_dragged_pre`, including dialogs, confirmation prompts, books, lecterns and sign editors. A move with no change in position, a controller's or the keyboard focus's pointer, and a screen that holds the pointer grab (`ScreensClientHost::set_pointer_grab`: its motion is `screen_pointer_motion`) fire nothing. With no listener nothing is built.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseMovedPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenMouseMovedPre(java.lang.Object screen, java.lang.Object delta, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}