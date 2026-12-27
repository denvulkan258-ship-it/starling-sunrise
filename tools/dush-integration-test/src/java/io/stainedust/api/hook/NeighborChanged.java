package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An authoritative server is about to deliver `neighborChanged`. State and block IDs are valid in this level's registries for this call. The host is the level writer vanilla's `neighborChanged` gets: a part may read its inputs (`signal`, `has_neighbor_signal`), schedule its tick, as a diode does (`DiodeBlock.checkTickOnNeighbor`), and set blocks, as `RedstoneLampBlock` lights itself at once (`level.setBlock(pos, state.cycle(LIT), 2)`). A write's own neighbour updates run next, before the rest of the update that delivered this call (`CollectingNeighborUpdater`), as `Level.setBlock` from inside `neighborChanged` runs them. The block's own handling then runs with the state it was called with.
 */
@SideAnnotation(Side.SERVER)
public interface NeighborChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void neighborChanged(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object changed, java.lang.Boolean moved, java.lang.Object ticks, CallbackInfo ci);
}