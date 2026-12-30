package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register suppliers for entity model layers (NeoForge's `EntityRenderersEvent.RegisterLayerDefinitions`). Called once at client startup. Use [`RegisterLayerDefinitionsEvent::register`] to bind each layer ID to its supplier; accepted suppliers run once when the layer table is frozen. A supplier panic is logged and shown in a client error toast naming its mod; other suppliers still run. Bake the realized definitions through `ClientHost::bake_layer`. API @API:model_layers@.
 */
public final class RegisterLayerDefinitions {
    public static final String ID = "register_layer_definitions";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 5;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterLayerDefinitionsEvent";

    private RegisterLayerDefinitions() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
