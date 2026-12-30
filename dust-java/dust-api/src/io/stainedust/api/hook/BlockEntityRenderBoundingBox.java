package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Where the mod block entity at `pos` draws, for culling (NeoForge's `getRenderBoundingBox`): `bounds` is min x, y, z then max x, y, z, in blocks from the block's lower north-west corner. It starts as the block with a block of margin around it; widen it when your `block_entity_submit` draws further (a tall shaft, a beam), or set an infinite value for one never frustum-culled; the view distance (`block_entity_view_distance`) still applies. Asked once a frame for each within its view distance (`block_entity_view_distance`) whose chunk is drawn. `entity` borrows the same resident data as `block_entity_submit`.
 */
public final class BlockEntityRenderBoundingBox {
    public static final String ID = "block_entity_render_bounding_box";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:BlockEntityRenderBoundingBoxEvent";

    private BlockEntityRenderBoundingBox() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
