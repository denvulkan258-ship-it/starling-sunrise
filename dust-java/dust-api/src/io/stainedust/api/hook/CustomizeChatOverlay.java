package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The in-game chat is about to be drawn (NeoForge's `CustomizeGuiOverlayEvent.Chat`, in `Gui.renderChat`): `x` and `y` come in as the chat's bottom-left corner in GUI pixels (0 and the GUI height minus 40, vanilla's place); move them to draw the chat elsewhere. `focused` is whether the chat screen is open, and `gui_width`/`gui_height` the scaled GUI size. Asked once a frame the chat layer draws, focused or not; not while the chat is hidden (F1 with the chat closed). Only the drawing moves: the chat screen's input box, and clicks and hovers on messages, stay where vanilla puts them, as with NeoForge. Client-side.
 */
public final class CustomizeChatOverlay {
    public static final String ID = "customize_chat_overlay";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private CustomizeChatOverlay() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
