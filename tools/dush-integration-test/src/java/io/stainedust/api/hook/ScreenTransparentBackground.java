package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Screen.renderTransparentBackground`: draws the translucent dark background behind an in-game screen (inventory, container, creative, book, sign, editor). Set `canceled` (or return `Flow::Cancel`) to suppress the vanilla dark gradient, allowing a mod to draw its own background or apply menu background blur via `Host::apply_screen_blur`. API @API:screen_transparent_background@.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenTransparentBackground {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenTransparentBackground(java.lang.String screen, java.lang.Object batch, java.lang.Boolean canceled, CallbackInfo ci);
}