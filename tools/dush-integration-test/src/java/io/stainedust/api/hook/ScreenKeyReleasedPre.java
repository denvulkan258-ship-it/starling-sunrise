package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before the currently open screen handles a named key's release. Window releases, control-socket `key ... up`, and the release phase of `key ... tap` reach the current receiving screen, even if it did not see the press. Cancel skips the screen handler and Post. A cancelled window Pre still releases the device key and applies mapped keyboard release cleanup. A cancelled socket Pre skips the ordinary control-key release; a held mapping can stay down. Cancelling an unhandled release in Post instead skips normal mapped release on either route, after the screen has declined.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenKeyReleasedPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void screenKeyReleasedPre(java.lang.Object screen, java.lang.String key, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}