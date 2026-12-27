package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Declare atlases beside the game's (`RegisterTextureAtlasesEvent`). Call `event.register(atlas)` with each `TextureAtlasRegistration`, which names the atlas definition that lists its sprites. Called at first client load and every resource reload, before textures are stitched.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterTextureAtlases {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerTextureAtlases(java.util.List<java.lang.Object> atlases, CallbackInfo ci);
}