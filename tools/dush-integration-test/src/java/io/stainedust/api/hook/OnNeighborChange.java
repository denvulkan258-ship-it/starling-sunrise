package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A neighbouring block entity changed, was created or removed. Vanilla comparator processing runs first.
 */
@SideAnnotation(Side.SERVER)
public interface OnNeighborChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onNeighborChange(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object neighbor, CallbackInfo ci);
}