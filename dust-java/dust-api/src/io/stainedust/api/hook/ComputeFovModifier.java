package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ComputeFovModifierEvent`: the effective camera player's FOV scale (the local player, or the player being spectated), before camera easing. `player` is that player's handle, `raw` is `AbstractClientPlayer.getFieldOfViewModifier`'s product before its final `Mth.lerp`, and `effect_scale` is the Field of View Effects setting the lerp uses. `modifier` starts as `Mth.lerp(effect_scale, 1, raw)`, the value vanilla uses; write it to change the field of view. At `effect_scale` 0 that start is 1 whatever `raw` is. The hook doesn't fire for a non-player camera, for a player with no handle (a detached spectated snapshot), or while the camera player scopes with a spyglass in first person (`AbstractClientPlayer.getFieldOfViewModifier` returns `0.1` before the event). Invalid values or values outside 0.01..=10 revert to the start.
 */
public final class ComputeFovModifier {
    public static final String ID = "compute_fov_modifier";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ComputeFovModifier() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
