package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A key release that neither the receiving screen nor its mounted widgets took (`ScreenEvent.KeyReleased.Post`, vanilla's `Screen.keyReleased` returning false): `key` and `modifiers` as in `screen_key_released_pre`. Set `canceled` and the release counts as handled: the game's own key handling never sees it, so a held mapping stays down; cancel a release only when you cancelled the press it ends. Fires for window key releases and the control socket's `key ... up` and release phase of `key ... tap`, on the receiving screen and only when the matching Pre did not cancel it. A controller does not synthesize this hook.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenKeyReleasedPost {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenKeyReleasedPost(java.lang.Object screen, java.lang.String key, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}