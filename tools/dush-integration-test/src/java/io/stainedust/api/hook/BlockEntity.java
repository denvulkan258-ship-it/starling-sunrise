package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Initial saved data for a declared block entity (`EntityBlock.newBlockEntity`), fired inside the write that creates it (`LevelChunk.setBlockState`), on a server and on a client of one. `state` is the actual placed state for a block declared through `stateful_block_entity`; its properties are available through the Host's state registry. The declaration owns the type id. No answer creates no entity for a state-aware factory; other declared types start with an empty compound. The level is read-only, as `newBlockEntity` gets no level.
 */
@SideAnnotation(Side.BOTH)
public interface BlockEntity {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void blockEntity(java.lang.String block, java.lang.Object state, java.util.Optional<java.lang.Object> entity, CallbackInfo ci);
}