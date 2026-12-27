package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Gui.setScreen` is about to replace the `current` screen with `new` (`ScreenEvent.Opening`; the screen `playing` is none: vanilla's null). Answer `ScreenOpening::Cancel` to keep the current one, `ScreenOpening::ModScreen` to open a mod's own screen instead, or `ScreenOpening::Vanilla` to open another vanilla screen instead. A new chat screen instance can replace another chat screen; `current` is the foreground screen, including a prompt or editor it will replace. The waiting screen and a warning's live return dialog can replace a receiver with the same `dialog` id. `Cancel` keeps its mounted widgets and focus, without emitting Closing or the replacement's Init.Post. A server's container close that leaves no screen fires no Opening and can't be cancelled; `screen_closing` still gets the screen it closes. One that opens the title or the death screen fires Opening for it. Vanilla Options subscreens announce distinct `ScreenView.id` values (`options`, `video_settings`, `sound_options`, `controls`, `key_binds`, `mouse_settings`, `chat_options`, `accessibility_options`, `language_select`, `font_options`, `resource_packs`, `skin_customization`, `online_options`, `credits_and_attribution`, `hdr_calibration`) through this same transition path.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenOpening {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void screenOpening(java.lang.Object current, java.lang.Object _new, java.util.Optional<java.lang.Object> outcome, CallbackInfo ci);
}