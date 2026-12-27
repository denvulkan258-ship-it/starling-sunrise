package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mouse wheel scroll that the receiving screen (and its mounted widgets) did not handle (`ScreenEvent.MouseScrolled.Post`, vanilla's `Screen.mouseScrolled` returning false): `scroll` and `modifiers` as in `screen_mouse_scrolled_pre`. Not cancellable. Fires on the receiving screen only when unhandled and when the matching Pre did not cancel it, on the window only, for real mouse input and not a pad's or keyboard focus's.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseScrolledPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenMouseScrolledPost(java.lang.Object screen, java.lang.Object scroll, java.lang.Integer modifiers, CallbackInfo ci);
}