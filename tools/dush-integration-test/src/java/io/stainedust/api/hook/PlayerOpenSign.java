package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player opened a sign for editing, after the editor state was made. `front` selects the front or back side. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerOpenSign {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerOpenSign(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Boolean front, CallbackInfo ci);
}