package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * How far from the camera the mod block entity of block `block` draws, in blocks (vanilla's `BlockEntityRenderer.getViewDistance`): 64 unless a part answers. Set `distance` for your own block: further for something seen from afar (a beacon-like beam, a large display), nearer for small detail. It is asked once for each mod block, the first time this client draws block entities, and kept: never per frame. A value that isn't finite and above 0 is ignored. Beyond NeoForge: the renderer's own method, no event.
 */
public final class BlockEntityViewDistance {
    public static final String ID = "block_entity_view_distance";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:BlockEntityViewDistanceEvent";

    private BlockEntityViewDistance() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
