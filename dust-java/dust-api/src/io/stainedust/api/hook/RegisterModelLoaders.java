package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the model loaders a mod adds (NeoForge's `ModelEvent.RegisterLoaders`). Asked once at start on the client, before resources load. Use [`RegisterModelLoadersEvent::register`] to bind each loader identifier to its schema and bake callback. Each model and set of resolved texture slots invokes that callback once per load or reload. The callback's quads replace the cuboid geometry unless the loader explicitly delegates to the cuboid decoder. An absent required loader rejects its declaring model file. A reference to that file uses the missing model at that link without discarding a descendant's own geometry. Duplicates and collisions with built-ins (`neoforge:composite`, `neoforge:obj`, `neoforge:empty`, `fusion:model`) are registration errors.
 */
public final class RegisterModelLoaders {
    public static final String ID = "register_model_loaders";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterModelLoadersEvent";

    private RegisterModelLoaders() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
