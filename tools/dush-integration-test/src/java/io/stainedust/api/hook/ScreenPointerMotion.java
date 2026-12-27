package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Raw pointer motion while a mod screen holds the pointer grab (`ScreensClientHost::set_pointer_grab`): `delta` is the device's relative movement (winit's `DeviceEvent::MouseMotion`), in the device's own units, not GUI pixels. It is not scaled by the mouse sensitivity option, since a screen is not the camera; the in-world camera and `calculate_player_turn` are untouched. `screen` is the grabbing screen (`screen.mod_screen` is its mod); its `mouse` stays where the grab put the cursor. A different moment from `screen_mouse_moved_pre`, which reports the cursor's movement in GUI pixels and does not fire while the grab holds. Fires only while that screen holds the grab, for the real pointer: a controller sends no motion, and a zero delta is not reported. Not cancellable.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenPointerMotion {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenPointerMotion(java.lang.Object screen, java.lang.Object delta, CallbackInfo ci);
}