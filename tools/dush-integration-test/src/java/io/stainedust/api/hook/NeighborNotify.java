package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The block at `pos` (`state`) is about to tell its neighbours it changed (NeoForge's `BlockEvent.NeighborNotifyEvent`): at `ServerLevel.updateNeighborsAt`, which notifies all six sides (`skipped_side` is `None`), and `updateNeighborsAtExceptFromFacing`, which notifies all but `skipped_side`. Set `cancel` and no neighbour hears, on both paths. Asked for every such update, redstone included: answer fast. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface NeighborNotify {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void neighborNotify(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> skippedside, java.lang.Boolean cancel, CallbackInfo ci);
}