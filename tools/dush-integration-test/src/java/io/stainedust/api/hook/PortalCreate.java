package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A Nether portal was built for a dimension travel, or an End platform was made for an arrival. `pos` is the lower corner of the Nether portal rectangle or the End platform origin. The completed blocks are already in the world.
 */
@SideAnnotation(Side.SERVER)
public interface PortalCreate {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void portalCreate(java.lang.String dimension, java.lang.Object pos, CallbackInfo ci);
}