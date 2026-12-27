package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a screen builds its default widgets (`ScreenEvent.Init.Pre`, vanilla's `Screen.init` / `Screen.rebuildWidgets`). Use `event.widgets` to mount widgets before the screen's own controls or remove widgets added by earlier `screen_init_pre` listeners. Cancelling suppresses the screen's own widgets only; the background, slots and pages still draw. `screen_init_post` still fires afterward with any widgets added here. A panicking listener publishes no edits and leaves cancellation unchanged. Vanilla Options subscreens report their own `ScreenView.id` (`video_settings`, `sound_options`, `controls`, etc.).
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenInitPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenInitPre(java.lang.Object screen, java.lang.Object widgets, java.lang.Boolean canceled, CallbackInfo ci);
}