package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether this block receives block entity changes through an adjacent conductor. Starts false.
 */
@SideAnnotation(Side.SERVER)
public interface WeakChanges {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void weakChanges(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Boolean receive, CallbackInfo ci);
}