package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player selected a loom pattern, after the loom menu accepted the button. `pattern` is the zero-based button index. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerLoomPatternSelect {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerLoomPatternSelect(java.math.BigInteger player, java.lang.String name, java.lang.Integer pattern, CallbackInfo ci);
}