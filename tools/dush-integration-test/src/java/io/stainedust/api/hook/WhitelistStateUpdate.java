package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The dedicated server's whitelist changed to `enabled`.
 */
@SideAnnotation(Side.SERVER)
public interface WhitelistStateUpdate {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void whitelistStateUpdate(java.lang.Boolean enabled, CallbackInfo ci);
}