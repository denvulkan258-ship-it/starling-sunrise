package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An authoritative server is about to deliver `neighborChanged`. State and block IDs are valid in this level's registries for this call. The host is the level writer vanilla's `neighborChanged` gets: a part may read its inputs (`signal`, `has_neighbor_signal`), schedule its tick, as a diode does (`DiodeBlock.checkTickOnNeighbor`), and set blocks, as `RedstoneLampBlock` lights itself at once (`level.setBlock(pos, state.cycle(LIT), 2)`). A write's own neighbour updates run next, before the rest of the update that delivered this call (`CollectingNeighborUpdater`), as `Level.setBlock` from inside `neighborChanged` runs them. The block's own handling then runs with the state it was called with.
 */
public final class NeighborChanged {
    public static final String ID = "neighbor_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private NeighborChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
