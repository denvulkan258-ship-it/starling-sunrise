package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player fills an empty bucket (`stack`) at `pos`: `BucketItem.use`'s pickup branch, once `Level.mayInteract` allows it and before `BucketPickup.pickupBlock`. Set `canceled` and the bucket does nothing. Emptying a bucket is `bucket_empty`'s moment, not this one. Server-side, for every player of the world (`host.players().acting_player()` says who).
 */
@SideAnnotation(Side.SERVER)
public interface FillBucket {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void fillBucket(java.lang.Object stack, java.lang.Object pos, java.lang.Boolean canceled, CallbackInfo ci);
}