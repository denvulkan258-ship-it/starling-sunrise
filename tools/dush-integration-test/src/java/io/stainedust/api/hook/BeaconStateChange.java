package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A beacon at `pos` activated or deactivated after its beam was checked. `active` says whether it now has a complete pyramid. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BeaconStateChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void beaconStateChange(java.lang.String dimension, java.lang.Object pos, java.lang.Boolean active, CallbackInfo ci);
}