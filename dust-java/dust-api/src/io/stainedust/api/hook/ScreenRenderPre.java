package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before the open screen draws itself (`ScreenEvent.Render.Pre`, vanilla's `Screen.renderWithTooltips`): draw to put something under it, or set `canceled` and the screen is not drawn, and neither is its `screen_render_background` or `screen_render_foreground`. The world, the HUD layers and the toasts still draw, and `screen_render_post` still fires. Fires once a frame on the window, for the screens `screen_render_post` covers: a screen of the game's, the title's own screens, Win and Options. Not while playing with no screen, nor for a server dialog, the server pack, link and code-of-conduct prompts, a book or a sign editor drawn over gameplay. Draw with `native_fill`, `native_sprite` and `native_text`; `screen.rect` is the screen's container panel (or the whole window). Receives `&dyn ClientHost` while drawing reads the widget override table: change widgets from a tick, input or widget callback; the effect shows on the next frame.
 */
public final class ScreenRenderPre {
    public static final String ID = "screen_render_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenRenderPreEvent";

    private ScreenRenderPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
