package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Skull models for a mod's own skull types (NeoForge's `EntityRenderersEvent.CreateSkullModels`): call `event.register(model)` with one `SkullModel` per type, giving its `kind`, model layer and default texture. A `minecraft:head` item model may then name the kind, so the head draws in hand, in a GUI and in an item frame. Called once at client startup. Any valid canonical `<namespace>:<path>` identifier (including `minecraft:` for non-vanilla paths) is accepted; invalid identifiers, the seven built-in vanilla skull types (`minecraft:skeleton`, `minecraft:wither_skeleton`, `minecraft:player`, `minecraft:zombie`, `minecraft:creeper`, `minecraft:piglin`, `minecraft:dragon`), duplicate registrations, entries with a layer neither a mod nor vanilla has, or entries with an empty texture are logged and left out. API @API:create_skull_models@.
 */
public final class CreateSkullModels {
    public static final String ID = "create_skull_models";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CreateSkullModelsEvent";

    private CreateSkullModels() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
