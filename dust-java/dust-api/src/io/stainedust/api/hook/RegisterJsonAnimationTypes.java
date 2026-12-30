package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the custom animation targets and interpolations a mod adds for keyframe animation files to name (NeoForge's `RegisterJsonAnimationTypesEvent`). Asked once at start on the client, before resources load. Use [`RegisterJsonAnimationTypesEvent::register_target`] and [`RegisterJsonAnimationTypesEvent::register_interpolation`] to bind each identifier directly to its callbacks. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; duplicates and collisions with the built-in targets (`minecraft:position`, `minecraft:rotation`, `minecraft:scale`) or built-in interpolations (`minecraft:linear`, `minecraft:catmullrom`) are rejected as registration errors.
 */
public final class RegisterJsonAnimationTypes {
    public static final String ID = "register_json_animation_types";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterJsonAnimationTypesEvent";

    private RegisterJsonAnimationTypes() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
