package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Files were dropped on the window while a screen is open (vanilla's `Screen.onFilesDrop`, called by `MouseHandler.onDrop` with the whole drop as one list). NeoForge's `ScreenEvent` has no event for it, so this hook has no NeoForge name. `paths` are the dropped files as the operating system gave them, in the order it gave them: a path that is not valid UTF-8 is passed through unchanged, so compare and open paths as `Path`, not as text. The game reads no file; the mod reads the ones it wants. `screen` is the screen that is open when the drop ends, a vanilla screen or a mod's (`screen.mod_screen` is its mod). Observe only: the hook cannot cancel or mark the drop handled, and the game's own handling (the resource-pack screens take a dropped pack) always runs. A drop that arrives with no screen open, or with no listener, fires nothing. Client only: no packet is sent.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenFilesDropped {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenFilesDropped(java.lang.Object screen, java.lang.Object paths, CallbackInfo ci);
}