package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The values native mods hand their shader packs in this frame, `partial` ticks past the last tick (0 to 1): a pack's WGSL reads them as `frame.mods` (eight `vec4<f32>`). Write the slots your own pack reads; a mod that bundles its pack as `native-<mod id>` is the one that pack is for. Asked once a frame while a pack is on; a value that isn't finite reads as 0 (`native_shader_params_now`).
 */
@SideAnnotation(Side.CLIENT)
public interface ShaderParams {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void shaderParams(java.lang.Float partial, java.lang.Object params, CallbackInfo ci);
}