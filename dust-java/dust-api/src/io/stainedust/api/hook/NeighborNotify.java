package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The block at `pos` (`state`) is about to tell its neighbours it changed (NeoForge's `BlockEvent.NeighborNotifyEvent`): at `ServerLevel.updateNeighborsAt`, which notifies all six sides (`skipped_side` is `None`), and `updateNeighborsAtExceptFromFacing`, which notifies all but `skipped_side`. Set `cancel` and no neighbour hears, on both paths. Asked for every such update, redstone included: answer fast. Server-side.
 */
public final class NeighborNotify {
    public static final String ID = "neighbor_notify";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private NeighborNotify() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
