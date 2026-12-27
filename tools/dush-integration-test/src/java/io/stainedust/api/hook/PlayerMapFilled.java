package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player filled an empty map, after the filled map and its saved data were created. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerMapFilled {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerMapFilled(java.math.BigInteger player, java.lang.String name, java.lang.Integer mapid, CallbackInfo ci);
}