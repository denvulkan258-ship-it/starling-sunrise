package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Initial saved data for a declared block entity (`EntityBlock.newBlockEntity`), fired inside the write that creates it (`LevelChunk.setBlockState`), on a server and on a client of one. `state` is the actual placed state for a block declared through `stateful_block_entity`; its properties are available through the Host's state registry. The declaration owns the type id. No answer creates no entity for a state-aware factory; other declared types start with an empty compound. The level is read-only, as `newBlockEntity` gets no level.
 */
public final class BlockEntity {
    public static final String ID = "block_entity";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:BlockEntityEvent";

    private BlockEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
