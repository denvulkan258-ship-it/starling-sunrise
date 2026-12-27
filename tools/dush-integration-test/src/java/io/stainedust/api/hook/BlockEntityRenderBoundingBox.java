package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Where the mod block entity at `pos` draws, for culling (NeoForge's `getRenderBoundingBox`): `bounds` is min x, y, z then max x, y, z, in blocks from the block's lower north-west corner. It starts as the block with a block of margin around it; widen it when your `block_entity_submit` draws further (a tall shaft, a beam), or set an infinite value for one never frustum-culled; the view distance (`block_entity_view_distance`) still applies. Asked once a frame for each within its view distance (`block_entity_view_distance`) whose chunk is drawn. `entity` borrows the same resident data as `block_entity_submit`.
 */
@SideAnnotation(Side.CLIENT)
public interface BlockEntityRenderBoundingBox {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void blockEntityRenderBoundingBox(java.lang.Object pos, java.lang.String block, java.lang.Object state, java.lang.Object entity, java.lang.Object bounds, CallbackInfo ci);
}