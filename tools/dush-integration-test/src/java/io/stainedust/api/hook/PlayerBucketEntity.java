package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player caught a mob in a bucket, after it was removed and the filled bucket was given. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerBucketEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerBucketEntity(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, java.lang.String entity, CallbackInfo ci);
}