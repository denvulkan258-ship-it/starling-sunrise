package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A held-button pointer movement that the receiving screen (and its mounted widgets) did not handle (`ScreenEvent.MouseDragged.Post`, vanilla's `Screen.mouseDragged` returning false): `button`, `delta` (GUI pixels, `screen.mouse` the new position) and `modifiers` as in `screen_mouse_dragged_pre`. Not cancellable. Fires on the receiving screen only when unhandled and when the matching Pre did not cancel it, on the window only, for real mouse input and not a pad's or keyboard focus's.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseDraggedPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenMouseDraggedPost(java.lang.Object screen, java.lang.Integer button, java.lang.Object delta, java.lang.Integer modifiers, CallbackInfo ci);
}