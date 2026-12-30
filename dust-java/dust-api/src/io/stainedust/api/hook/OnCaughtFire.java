package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, a neighbour of fire passed its burn roll. `state` is still at `pos`; `face` points toward the fire. The spread, burn and (when replacing with fire) ignite cancel gates run first. The listener may write or schedule ticks, but the pending fire/air replacement overwrites any write at `pos`, then TNT is primed. Fire spread has no igniter and an empty stack, so neither is passed. Lava, lightning, spread into air, flint and steel, TNT use, burning projectiles, redstone and dispensers are outside this spread-only hook.
 */
public final class OnCaughtFire {
    public static final String ID = "on_caught_fire";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private OnCaughtFire() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
