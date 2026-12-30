package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * What clients get of the block entity at `pos` when its `id` is yours (`BlockEntity.getUpdateTag`): set `tag` to it, read from `entity` alone. Asked on the server whenever a chunk holding it is sent and whenever its block changes, on the server thread; a client's copy of the block entity (made by `block_entity` there) merges it into its `nbt`. Leave it unset to send no tag of yours. A block change puts the one-shot fields of `BlockEntityView::set_client_update_fields` over it, and sends them alone when it is unset.
 */
public final class BlockEntityUpdateTag {
    public static final String ID = "block_entity_update_tag";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:BlockEntityUpdateTagEvent";

    private BlockEntityUpdateTag() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
