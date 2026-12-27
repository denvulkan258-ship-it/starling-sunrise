package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server explosion is about to begin at `center`, with `radius` (Bukkit's `ExplosionPrimeEvent`). This is listen-only: the explosion proceeds as usual. Server-side, including the single-player server.
 */
@SideAnnotation(Side.SERVER)
public interface ExplosionPrime {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void explosionPrime(java.lang.Object center, java.lang.Float radius, CallbackInfo ci);
}