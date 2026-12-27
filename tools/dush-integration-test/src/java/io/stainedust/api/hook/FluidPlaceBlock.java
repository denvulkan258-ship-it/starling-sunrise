package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Liquid at `liquid_pos` is about to place `state` at `pos`. Set `cancel` to prevent placement or change `new_state` to replace it. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FluidPlaceBlock {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void fluidPlaceBlock(java.lang.Object dimension, java.lang.Object pos, java.lang.Object liquidpos, java.lang.Object state, java.lang.Object newstate, java.lang.Boolean cancel, CallbackInfo ci);
}