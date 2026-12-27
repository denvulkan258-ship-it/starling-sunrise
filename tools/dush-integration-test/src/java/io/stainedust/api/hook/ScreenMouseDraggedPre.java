package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a real held-button movement reaches screen drag handlers. `screen.mouse` is the current GUI position; `delta` is its GUI-space movement. Cancel keeps the new cursor position but skips all screen drag handlers. Same receiving screens as `screen_mouse_button_pressed_pre`, including dialogs, confirmation prompts, books, lecterns and sign editors.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseDraggedPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenMouseDraggedPre(java.lang.Object screen, java.lang.Integer button, java.lang.Object delta, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}