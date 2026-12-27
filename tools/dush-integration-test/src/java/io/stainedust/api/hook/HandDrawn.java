package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The first-person hand is drawn (see [`HandDrawn`]), on every frame [`world_drawn`] runs, with no hand too. This is the frame's moment after the hand pass; the per-hand callback before submit, NeoForge's `RenderHandEvent`, is [`render_hand`].
 */
@SideAnnotation(Side.CLIENT)
public interface HandDrawn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void handDrawn(java.lang.Object hand, CallbackInfo ci);
}