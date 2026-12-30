package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Declare atlases beside the game's (`RegisterTextureAtlasesEvent`). Call `event.register(atlas)` with each `TextureAtlasRegistration`, which names the atlas definition that lists its sprites. Called at first client load and every resource reload, before textures are stitched.
 */
public final class RegisterTextureAtlases {
    public static final String ID = "register_texture_atlases";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterTextureAtlasesEvent";

    private RegisterTextureAtlases() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
