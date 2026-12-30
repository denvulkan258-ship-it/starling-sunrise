package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A client tick of this client's copy of the mod block entity (`ClientLevel.tickBlockEntities`), when its type is yours and its registered type's ticker accepts this state on the client: once per client tick while the level runs, in vanilla's ticker order among the others, whether or not the copy is drawn. `event.subject` is a [`BlockEntityClientScope`](mod_api::BlockEntityClientScope): borrow a read-only [`BlockEntityReadView`](mod_api::BlockEntityReadView) through `with_view` for the resident copy's handle, position, level, block state, data slots, item slots and merged NBT (`block_entity_update_tag`), and borrow `ClientHost` sequentially through `host()` to start, stop and fade sounds or add particles. Never called on a server, and never again for a copy removed or whose chunk unloaded.
 */
public final class BlockEntityClientTick {
    public static final String ID = "block_entity_client_tick";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:BlockEntityClientTickEvent";

    private BlockEntityClientTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
