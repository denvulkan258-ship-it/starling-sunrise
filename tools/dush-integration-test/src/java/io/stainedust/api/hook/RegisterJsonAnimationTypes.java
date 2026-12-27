package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the custom animation targets and interpolations a mod adds for keyframe animation files to name (NeoForge's `RegisterJsonAnimationTypesEvent`). Asked once at start on the client, before resources load. Use [`RegisterJsonAnimationTypesEvent::register_target`] and [`RegisterJsonAnimationTypesEvent::register_interpolation`] to bind each identifier directly to its callbacks. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; duplicates and collisions with the built-in targets (`minecraft:position`, `minecraft:rotation`, `minecraft:scale`) or built-in interpolations (`minecraft:linear`, `minecraft:catmullrom`) are rejected as registration errors.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterJsonAnimationTypes {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerJsonAnimationTypes(java.util.List<java.lang.Object> types, CallbackInfo ci);
}