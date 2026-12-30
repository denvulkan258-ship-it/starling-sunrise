package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Models no blockstate names, registered once on the client before resources load. Use [`StandaloneModelsEvent::register_model`] for plain files or [`StandaloneModelsEvent::register`] to bind a baker and its file dependencies. Every resource load rebakes both from the active pack files. Failed bakes publish no model and log the registering mod. Look up results through `RenderAssets::model` in or after `model_baking_completed`.
 */
public final class StandaloneModels {
    public static final String ID = "standalone_models";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:StandaloneModelsEvent";

    private StandaloneModels() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
