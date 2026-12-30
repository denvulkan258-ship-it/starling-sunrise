package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Every model of a resource load is baked and published (`ModelEvent.BakingCompleted`): the block and item models and the standalone ones mods asked for (`standalone_models`), in the store `model` now reads. Fires once per successful model load, after both `texture_atlas_stitched` calls, at the model manager's apply step on first load and reload. Listeners ordered after the model manager apply after this hook. It precedes `client_setup` on startup and `client_resources_reloaded` on later reloads. A refused prepare fires nothing, and the old handles stay valid. Resolve models once through `render_assets().model` and keep the `ModelRef`s until the next `model_baking_completed`, when the old ones answer `ModelError::StaleModel`. Use `host.render_assets().baked_model(key)` to borrow published geometry during this callback; it does not edit the store. Never look them up by name every frame. Client-side. A panic rolls back the callback's journaled writes; the mod is reported and its callback skipped for the session without suppressing other mods' notifications.
 */
public final class ModelBakingCompleted {
    public static final String ID = "model_baking_completed";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ModelBakingCompleted() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
