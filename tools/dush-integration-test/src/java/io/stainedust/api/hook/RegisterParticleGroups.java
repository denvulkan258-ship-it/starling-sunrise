package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the render groups a mod's particles draw in (NeoForge's `RegisterParticleGroupsEvent`). Called once at client startup. Use [`RegisterParticleGroupsEvent::register`] to bind an ID to a factory run once per particle engine construction. Sprite loads and reloads only resolve each particle type against the constructed groups.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterParticleGroups {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerParticleGroups(java.util.List<java.lang.Object> groups, CallbackInfo ci);
}