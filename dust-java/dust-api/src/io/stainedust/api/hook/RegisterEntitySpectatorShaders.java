package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the screen effect spectating an entity type puts on, once at client startup (NeoForge's `RegisterEntitySpectatorShadersEvent`), as vanilla's creeper, spider and enderman do. Pass each `EntitySpectatorShader` to `event.register(shader)`. The first registration for an entity type wins, vanilla's own counting as first, so a mod can't change what the vanilla mobs show; a skipped or malformed registration is logged. The effect applies while the first-person view follows that entity, and the third-person view or leaving it clears it.
 */
public final class RegisterEntitySpectatorShaders {
    public static final String ID = "register_entity_spectator_shaders";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterEntitySpectatorShadersEvent";

    private RegisterEntitySpectatorShaders() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
