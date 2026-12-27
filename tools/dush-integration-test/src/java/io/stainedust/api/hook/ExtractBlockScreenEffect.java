package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before an overlay from `ScreenEffectRenderer` is drawn, once a frame per eligible overlay: `Block` with the view-blocking `state` at `pos` the camera is inside, `Water` with water's default `state` at the eye's block `pos`, and `Fire` with fire's default `state` at the player's block `pos`. Never for a spectator; `Water` and `Fire` only in first person. Water eligibility comes from the player's eye fluid, sampled through death tick 20. While the death screen stays open after removal, extraction keeps that last sample. `camera_submersion` can still override it at the eye. Cancel to leave the vanilla overlay out, except that a selected fire renderer still decides whether its vanilla quads follow it. Use [`ExtractBlockScreenEffectEvent::set_custom_renderer`] to prepend or replace the quads. A failed listener leaves the previous choice and cancellation intact so later eligible listeners still run. A panic disables that mod's listener for the session and is reported in the log and the client error toast. `partial_tick` is world interpolation; `player_partial_tick` is local-player interpolation, which continues when the level is frozen. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ExtractBlockScreenEffect {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void extractBlockScreenEffect(java.lang.Object effect, java.lang.Object state, java.lang.Object pos, java.lang.Float partialtick, java.lang.Float playerpartialtick, java.lang.Boolean canceled, java.util.Optional<java.lang.Object> renderer, CallbackInfo ci);
}