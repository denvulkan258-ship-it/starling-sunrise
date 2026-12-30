package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server explosion is about to happen (`ExplosionEvent.Start`, in `ServerLevel.explode` before `ServerExplosion.explode`): every one, TNT, creepers, beds and anchors, fireballs, withers, end crystals and wind bursts. Set `cancel` and nothing of it happens: no blocks, no damage or knockback, no sound, particles or game event. Before `explosion_prime`, which a cancel skips. Server-side.
 */
public final class ExplosionStart {
    public static final String ID = "explosion_start";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ExplosionStartEvent";

    private ExplosionStart() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
