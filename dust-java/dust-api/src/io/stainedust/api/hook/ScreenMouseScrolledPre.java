package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The wheel turned over the open screen (`ScreenEvent.MouseScrolled.Pre`, vanilla's `Screen.mouseScrolled`): `screen` is the screen it is, `screen.mouse` where the pointer is (so there is no position of its own), `scroll` the wheel's movement in x and y as the game's own scroll handler scales it (a line times the wheel sensitivity: with Discrete Scrolling on, a notch is ±1, its sign only; a touchpad's pixels are divided by 30), and `modifiers` GLFW's bits (shift 1, control 2, alt 4, super 8). Set `canceled` and nothing the screen would scroll moves: not the bundle under the pointer, nor a list, slider, scrollbar or map. Nothing else reads the wheel while a screen of the game's is open, so no hotbar slot changes either. Fires before the receiving screen scrolls, including the title's screens and a dialog, confirmation prompt, book, lectern or sign editor in front of another screen. With no screen, on the connection or world-loading screen itself, or during a closing save, it does not fire. A window wheel event (including the control socket's `scroll-at`) fires it; a gamepad or keyboard focus move does not.
 */
public final class ScreenMouseScrolledPre {
    public static final String ID = "screen_mouse_scrolled_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenMouseScrolledPreEvent";

    private ScreenMouseScrolledPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
