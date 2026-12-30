package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Registers logical-client sprite-set factories for already registered [`ParticleType`]s (NeoForge's `RegisterParticleProvidersEvent`). Each provider creates owned particles from typed options. The last successful registration per type wins. Sprite reload drops live and pending instances and binds the factories to the new sprite sets. If a listener panics or a phase call is refused, none of its registrations take effect.
 */
public final class RegisterParticleProviders {
    public static final String ID = "register_particle_providers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterParticleProvidersEvent";

    private RegisterParticleProviders() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
