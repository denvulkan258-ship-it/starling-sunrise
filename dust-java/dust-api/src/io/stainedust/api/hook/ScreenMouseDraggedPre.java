package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a real held-button movement reaches screen drag handlers. `screen.mouse` is the current GUI position; `delta` is its GUI-space movement. Cancel keeps the new cursor position but skips all screen drag handlers. Same receiving screens as `screen_mouse_button_pressed_pre`, including dialogs, confirmation prompts, books, lecterns and sign editors.
 */
public final class ScreenMouseDraggedPre {
    public static final String ID = "screen_mouse_dragged_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenMouseDraggedPreEvent";

    private ScreenMouseDraggedPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
