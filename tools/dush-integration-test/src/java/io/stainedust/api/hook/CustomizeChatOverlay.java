package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The in-game chat is about to be drawn (NeoForge's `CustomizeGuiOverlayEvent.Chat`, in `Gui.renderChat`): `x` and `y` come in as the chat's bottom-left corner in GUI pixels (0 and the GUI height minus 40, vanilla's place); move them to draw the chat elsewhere. `focused` is whether the chat screen is open, and `gui_width`/`gui_height` the scaled GUI size. Asked once a frame the chat layer draws, focused or not; not while the chat is hidden (F1 with the chat closed). Only the drawing moves: the chat screen's input box, and clicks and hovers on messages, stay where vanilla puts them, as with NeoForge. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface CustomizeChatOverlay {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void customizeChatOverlay(java.lang.Integer guiwidth, java.lang.Integer guiheight, java.lang.Boolean focused, java.lang.Integer x, java.lang.Integer y, CallbackInfo ci);
}