package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the block-state definition types a mod adds (NeoForge's `RegisterBlockStateModels`, its `registerDefinition`). Asked once at start on the client, before resources load. Use [`RegisterBlockStateModelsEvent::register`] to bind each type identifier to its provider callback; a blockstate file whose `neoforge:definition_type` names a registered id invokes that provider directly on every load and reload. Any valid `<namespace>:<path>` identifier is accepted; a later registration for the same id replaces the earlier one.
 */
public final class RegisterBlockStateModels {
    public static final String ID = "register_block_state_models";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterBlockStateModelsEvent";

    private RegisterBlockStateModels() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
