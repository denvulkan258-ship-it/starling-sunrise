package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The foreground `screen` is being replaced (`ScreenEvent.Closing`), after `screen_opening` let it. This includes a prompt or editor replaced by chat, an outgoing chat instance even when the new one has the same ID, and transitions between distinct vanilla Options subscreens (`options`, `video_settings`, `sound_options`, `controls`, `key_binds`, `mouse_settings`, `chat_options`, `accessibility_options`, `language_select`, `font_options`, `resource_packs`, `skin_customization`, `online_options`, `credits_and_attribution`, `hdr_calibration`).
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenClosing {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenClosing(java.lang.Object screen, CallbackInfo ci);
}