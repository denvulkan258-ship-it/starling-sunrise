package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Presentation-only view transform applied at vanilla's `GameRenderer.bobHurt` / `bobView` stage, after hurt tilt and view bobbing and before rendering the world. It also runs when a screen has input focus and this world render stage still runs. `transform` starts at identity each frame. Listeners compose local rotations, translations, and scales onto it in dependency order (for example, camera shake scaled by [`ClientGuiOptions::screen_effect_scale`], recoil kicks, or lean tilts). Sunrise multiplies the composed matrix directly into the view-bob matrix with no artificial angle or offset caps. An operation returns `false` and keeps the current transform if its proposal or any affected frame composition cannot be inverted finitely. The camera position and angles, the audio listener, the player position and aim are unchanged.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderViewTransform {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderViewTransform(java.lang.Float partial, java.lang.Object transform, CallbackInfo ci);
}