package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a screen's preedit handler (`ScreenEvent.Preedit.Pre`, vanilla's `GuiEventListener.preeditUpdated`): the input method is composing `full_text` (empty when the composition ended), with the caret at byte `caret_position`, split into `blocks` of which `focused_block` is the one being converted. Set `canceled` and no text field sees it, and `screen_preedit_post` does not fire. Fires on the window while a screen is open, even when no text field is focused.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenPreeditPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenPreeditPre(java.lang.Object screen, java.lang.String fulltext, java.lang.Object caretposition, java.lang.Object blocks, java.lang.Object focusedblock, java.lang.Boolean canceled, CallbackInfo ci);
}