package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the render groups a mod's particles draw in (NeoForge's `RegisterParticleGroupsEvent`). Called once at client startup. Use [`RegisterParticleGroupsEvent::register`] to bind an ID to a factory run once per particle engine construction. Sprite loads and reloads only resolve each particle type against the constructed groups.
 */
public final class RegisterParticleGroups {
    public static final String ID = "register_particle_groups";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterParticleGroupsEvent";

    private RegisterParticleGroups() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
