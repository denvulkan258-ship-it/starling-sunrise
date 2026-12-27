package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server raid at `pos` changed to `state` (`triggered`, `victory`, `loss` or `stopped`). `raid` identifies its owning level, including a parked level. A terminal raid already removed from storage cannot be read.
 */
@SideAnnotation(Side.SERVER)
public interface RaidStateChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void raidStateChange(java.lang.Object raid, java.lang.Object pos, java.lang.String state, CallbackInfo ci);
}