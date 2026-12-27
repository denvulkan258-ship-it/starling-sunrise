package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the screen effect spectating an entity type puts on, once at client startup (NeoForge's `RegisterEntitySpectatorShadersEvent`), as vanilla's creeper, spider and enderman do. Pass each `EntitySpectatorShader` to `event.register(shader)`. The first registration for an entity type wins, vanilla's own counting as first, so a mod can't change what the vanilla mobs show; a skipped or malformed registration is logged. The effect applies while the first-person view follows that entity, and the third-person view or leaving it clears it.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterEntitySpectatorShaders {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerEntitySpectatorShaders(java.util.List<java.lang.Object> shaders, CallbackInfo ci);
}