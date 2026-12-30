package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The mod block entity has been added to its level, with saved data already applied, before its first tick (`IBlockEntityExtension.onLoad`). Fires once for each instance on both logical sides, including placement. A chunk loaded again creates new instances and calls this hook again. On a server, `block_entity_load_additional` reports the saved-data application first. `event.subject` is a [`BlockEntitySideScope`](mod_api::BlockEntitySideScope): `Server(scope)` lends a mutable [`BlockEntityView`](mod_api::BlockEntityView) and `&mut dyn ServerHost` sequentially, while `Client(scope)` lends a read-only [`BlockEntityReadView`](mod_api::BlockEntityReadView) and `&mut dyn ClientHost` sequentially. `block_entity_save_additional` is the separate server-side serialization hook.
 */
public final class BlockEntityOnLoad {
    public static final String ID = "block_entity_on_load";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:BlockEntityOnLoadEvent";

    private BlockEntityOnLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
