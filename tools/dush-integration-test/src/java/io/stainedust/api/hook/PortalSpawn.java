package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A fire placed at `pos` (`state`) found an empty obsidian frame, `shape`, and is about to fill it with a nether portal (`BlockEvent.PortalSpawnEvent`, in `BaseFireBlock.onPlace`), in the Overworld or the Nether. Set `cancel` and no portal forms: the fire stays where it can survive, as without a frame. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PortalSpawn {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void portalSpawn(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object shape, java.lang.Boolean cancel, CallbackInfo ci);
}