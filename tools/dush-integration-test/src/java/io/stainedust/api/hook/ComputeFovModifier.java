package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ComputeFovModifierEvent`: the effective camera player's FOV scale (the local player, or the player being spectated), before camera easing. `player` is that player's handle, `raw` is `AbstractClientPlayer.getFieldOfViewModifier`'s product before its final `Mth.lerp`, and `effect_scale` is the Field of View Effects setting the lerp uses. `modifier` starts as `Mth.lerp(effect_scale, 1, raw)`, the value vanilla uses; write it to change the field of view. At `effect_scale` 0 that start is 1 whatever `raw` is. The hook doesn't fire for a non-player camera, for a player with no handle (a detached spectated snapshot), or while the camera player scopes with a spyglass in first person (`AbstractClientPlayer.getFieldOfViewModifier` returns `0.1` before the event). Invalid values or values outside 0.01..=10 revert to the start.
 */
@SideAnnotation(Side.CLIENT)
public interface ComputeFovModifier {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void computeFovModifier(java.lang.Object player, java.lang.Float raw, java.lang.Float effectscale, java.lang.Float modifier, CallbackInfo ci);
}