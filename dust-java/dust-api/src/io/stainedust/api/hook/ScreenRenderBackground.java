package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The open screen is about to draw its contents (`ScreenEvent.Render.Background`, after vanilla's `renderBackground` and before `render`): draw here for what must sit under the screen's widgets, items and tooltips. Not cancellable. The screen has drawn its background panel; its widgets, slots and items draw over this hook. Screens without a panel, such as the title and chat, fire it before their contents. It does not fire when `screen_render_pre` cancelled. Fires once a frame on the window, for the screens `screen_render_post` covers: a screen of the game's, the title's own screens, Win and Options. Not while playing with no screen, nor for a server dialog, the server pack, link and code-of-conduct prompts, a book or a sign editor drawn over gameplay. Draw with `native_fill`, `native_sprite` and `native_text`; `screen.rect` is the screen's container panel (or the whole window). Receives `&dyn ClientHost` while drawing reads the widget override table: change widgets from a tick, input or widget callback; the effect shows on the next frame.
 */
public final class ScreenRenderBackground {
    public static final String ID = "screen_render_background";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenRenderBackgroundEvent";

    private ScreenRenderBackground() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
