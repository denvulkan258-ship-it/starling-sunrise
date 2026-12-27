package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `CustomClickActionEvent`: a server player's client sent a `custom` click action (a dialog button or a text component's click event): its id and optional payload. Vanilla only logs it; set `cancel` to skip that. Only play-phase clicks are reported: one sent during configuration (no player yet) is not. The player is not swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface CustomClickAction {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void customClickAction(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.String name, java.lang.String id, java.util.Optional<java.lang.Object> payload, java.lang.Boolean cancel, CallbackInfo ci);
}