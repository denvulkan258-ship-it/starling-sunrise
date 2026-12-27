package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, a neighbour of fire passed its burn roll. `state` is still at `pos`; `face` points toward the fire. The spread, burn and (when replacing with fire) ignite cancel gates run first. The listener may write or schedule ticks, but the pending fire/air replacement overwrites any write at `pos`, then TNT is primed. Fire spread has no igniter and an empty stack, so neither is passed. Lava, lightning, spread into air, flint and steel, TNT use, burning projectiles, redstone and dispensers are outside this spread-only hook.
 */
@SideAnnotation(Side.SERVER)
public interface OnCaughtFire {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onCaughtFire(java.lang.Object dimension, java.lang.Object state, java.lang.Object pos, java.lang.Object face, java.lang.Object ticks, CallbackInfo ci);
}