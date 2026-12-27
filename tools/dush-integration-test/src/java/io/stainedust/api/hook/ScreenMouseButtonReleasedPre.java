package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mouse button went up over the open screen (`ScreenEvent.MouseButtonReleased.Pre`, vanilla's `Screen.mouseReleased`), with the same `screen`, `button` and `modifiers` as `screen_mouse_button_pressed_pre` and fired at the same point. Set `canceled` and the release goes no further: a pressed slot keeps what it took and no drag, slider or scrollbar lets go. Cancel a release only when the press it ends was cancelled too: a release the screen took ends the drag or the scroll it began, as it does in vanilla, and no guard here un-cancels it. Same screens as the press; a press that opened another screen ends on that one.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseButtonReleasedPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenMouseButtonReleasedPre(java.lang.Object screen, java.lang.Integer button, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}