package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The models of your world fluids (NeoForge's `RegisterFluidModelsEvent`): call `event.register(model)` with a `FluidModel` per fluid whose look doesn't say all of it. Its sprites are block atlas textures, baked at every resource load from that pack's files; the tint stays the look's. A fluid without one draws its look's sprite on every surface, or water's textures when it has none. Asked at startup and on resource reload before baking, and only on the client.
 */
public final class RegisterFluidModels {
    public static final String ID = "register_fluid_models";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterFluidModelsEvent";

    private RegisterFluidModels() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
