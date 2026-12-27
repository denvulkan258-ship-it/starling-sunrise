package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player changed the page of a lectern, after its page and redstone pulse changed. `page` is the zero-based new page. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerLecternPageChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerLecternPageChange(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Integer page, CallbackInfo ci);
}