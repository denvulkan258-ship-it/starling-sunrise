package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Block.affectNeighborsAfterRemoval` for a mod's block: an authoritative server removed the block `state` from `pos` (`moved`: a piston pushed it) and has run its template class's own updates. Push onto `updates` the neighbour updates it wants, in order: `OutputSignal` (`updateNeighbourForOutputSignal`), `Neighbours` (`updateNeighborsAt`) and `NeighboursExcept(direction)` (`updateNeighborsAtExceptFromFacing`); the level runs each at once, as the block's own override would. Answered from inside the level's write: it reads, and cannot write blocks or spawn entities.
 */
public final class AffectNeighborsAfterRemoval {
    public static final String ID = "affect_neighbors_after_removal";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:AffectNeighborsAfterRemovalEvent";

    private AffectNeighborsAfterRemoval() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
