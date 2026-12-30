package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server explosion is about to begin at `center`, with `radius` (Bukkit's `ExplosionPrimeEvent`). This is listen-only: the explosion proceeds as usual. Server-side, including the single-player server.
 */
public final class ExplosionPrime {
    public static final String ID = "explosion_prime";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ExplosionPrime() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
