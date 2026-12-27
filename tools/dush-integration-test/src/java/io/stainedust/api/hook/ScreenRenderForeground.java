package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The open screen has drawn its contents (`ScreenEvent.Render.Foreground`, vanilla's point before the deferred tooltips and the preedit overlay). Not cancellable. Tooltips, the dragged stack and the preedit overlay draw over this hook; use `screen_render_post` for drawing over the screen's tooltips. It does not fire when `screen_render_pre` cancelled. Fires once a frame on the window, for the screens `screen_render_post` covers: a screen of the game's, the title's own screens, Win and Options. Not while playing with no screen, nor for a server dialog, the server pack, link and code-of-conduct prompts, a book or a sign editor drawn over gameplay. Draw with `native_fill`, `native_sprite` and `native_text`; `screen.rect` is the screen's container panel (or the whole window). Receives `&dyn ClientHost` while drawing reads the widget override table: change widgets from a tick, input or widget callback; the effect shows on the next frame.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenRenderForeground {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenRenderForeground(java.lang.Object draw, java.lang.Object screen, CallbackInfo ci);
}