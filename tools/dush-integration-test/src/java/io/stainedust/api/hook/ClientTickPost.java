package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Once every client tick, paused or not and on the title screen too, after the window's tick ran (NeoForge's `ClientTickEvent.Post`): the window's `Game` only, so not on a server's own tick (`server_tick` is that moment). Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientTickPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientTickPost(CallbackInfo ci);
}