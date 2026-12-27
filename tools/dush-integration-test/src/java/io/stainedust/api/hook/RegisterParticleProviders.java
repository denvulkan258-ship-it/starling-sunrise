package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Registers logical-client sprite-set factories for already registered [`ParticleType`]s (NeoForge's `RegisterParticleProvidersEvent`). Each provider creates owned particles from typed options. The last successful registration per type wins. Sprite reload drops live and pending instances and binds the factories to the new sprite sets. If a listener panics or a phase call is refused, none of its registrations take effect.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterParticleProviders {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerParticleProviders(java.lang.Object providers, CallbackInfo ci);
}