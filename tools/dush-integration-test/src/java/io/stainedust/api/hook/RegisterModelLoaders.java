package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the model loaders a mod adds (NeoForge's `ModelEvent.RegisterLoaders`). Asked once at start on the client, before resources load. Use [`RegisterModelLoadersEvent::register`] to bind each loader identifier to its schema and bake callback. Each model and set of resolved texture slots invokes that callback once per load or reload. The callback's quads replace the cuboid geometry unless the loader explicitly delegates to the cuboid decoder. An absent required loader rejects its declaring model file. A reference to that file uses the missing model at that link without discarding a descendant's own geometry. Duplicates and collisions with built-ins (`neoforge:composite`, `neoforge:obj`, `neoforge:empty`, `fusion:model`) are registration errors.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterModelLoaders {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerModelLoaders(java.util.List<java.lang.Object> loaders, CallbackInfo ci);
}