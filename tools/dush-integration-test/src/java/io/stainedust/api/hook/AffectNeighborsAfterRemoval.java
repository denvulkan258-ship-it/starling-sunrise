package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Block.affectNeighborsAfterRemoval` for a mod's block: an authoritative server removed the block `state` from `pos` (`moved`: a piston pushed it) and has run its template class's own updates. Push onto `updates` the neighbour updates it wants, in order: `OutputSignal` (`updateNeighbourForOutputSignal`), `Neighbours` (`updateNeighborsAt`) and `NeighboursExcept(direction)` (`updateNeighborsAtExceptFromFacing`); the level runs each at once, as the block's own override would. Answered from inside the level's write: it reads, and cannot write blocks or spawn entities.
 */
@SideAnnotation(Side.SERVER)
public interface AffectNeighborsAfterRemoval {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void affectNeighborsAfterRemoval(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Boolean moved, java.util.List<java.lang.Object> updates, CallbackInfo ci);
}