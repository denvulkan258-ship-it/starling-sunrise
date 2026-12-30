package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The values native mods hand their shader packs in this frame, `partial` ticks past the last tick (0 to 1): a pack's WGSL reads them as `frame.mods` (eight `vec4<f32>`). Write the slots your own pack reads; a mod that bundles its pack as `native-<mod id>` is the one that pack is for. Asked once a frame while a pack is on; a value that isn't finite reads as 0 (`native_shader_params_now`).
 */
public final class ShaderParams {
    public static final String ID = "shader_params";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ShaderParamsEvent";

    private ShaderParams() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
