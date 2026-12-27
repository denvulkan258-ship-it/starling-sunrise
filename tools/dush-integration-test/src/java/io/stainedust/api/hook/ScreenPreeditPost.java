package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After a screen's preedit handler (`ScreenEvent.Preedit.Post`) and only when no text field took the composition (the handler returned false: vanilla's focused field takes it, so this is a preedit no field wanted) and `screen_preedit_pre` did not cancel. Reports the receiver captured at Pre. A built-in mounted `TextField` can consume preedit; a custom `ScreenWidget` does not. Same arguments as Pre.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenPreeditPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenPreeditPost(java.lang.Object screen, java.lang.String fulltext, java.lang.Object caretposition, java.lang.Object blocks, java.lang.Object focusedblock, CallbackInfo ci);
}