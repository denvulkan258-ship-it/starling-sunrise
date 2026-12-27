package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Asked before the client plays a block's break sound: level event 2001, which a server sends for a broken block and the client's own predicted break also plays; the server thread never asks it. Return `Flow::Cancel` when the part played its own sound through `ClientHost` (or wants none) and vanilla should stay silent. Otherwise vanilla plays the state's break sound at the block's centre, at `(volume + 1) / 2` and pitch `* 0.8`. Air is never asked. The destroy particles that follow are `add_destroy_effects`' business and are drawn either way.
 */
@SideAnnotation(Side.CLIENT)
public interface PlayBreakSound {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playBreakSound(java.lang.Object state, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}