package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Opt a block with a registered block entity type into state-aware creation. Asked once per block when a level's immutable factory ownership table is built. Set true and never clear an earlier answer. For these blocks, `block_entity` receives the actual state and no answer creates no entity. Existing entities survive property changes within the same block.
 */
public final class StatefulBlockEntity {
    public static final String ID = "stateful_block_entity";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:StatefulBlockEntityEvent";

    private StatefulBlockEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
