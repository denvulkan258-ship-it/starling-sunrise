package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * How far from the camera the mod block entity of block `block` draws, in blocks (vanilla's `BlockEntityRenderer.getViewDistance`): 64 unless a part answers. Set `distance` for your own block: further for something seen from afar (a beacon-like beam, a large display), nearer for small detail. It is asked once for each mod block, the first time this client draws block entities, and kept: never per frame. A value that isn't finite and above 0 is ignored. Beyond NeoForge: the renderer's own method, no event.
 */
@SideAnnotation(Side.CLIENT)
public interface BlockEntityViewDistance {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void blockEntityViewDistance(java.lang.String block, java.lang.Double distance, CallbackInfo ci);
}