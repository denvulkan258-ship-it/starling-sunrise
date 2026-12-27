package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player named a mob with a name tag, after its name and persistence changed and the tag was consumed. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerNameEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerNameEntity(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, java.lang.String entityname, CallbackInfo ci);
}