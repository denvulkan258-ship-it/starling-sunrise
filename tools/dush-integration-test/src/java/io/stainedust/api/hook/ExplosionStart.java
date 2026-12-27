package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server explosion is about to happen (`ExplosionEvent.Start`, in `ServerLevel.explode` before `ServerExplosion.explode`): every one, TNT, creepers, beds and anchors, fireballs, withers, end crystals and wind bursts. Set `cancel` and nothing of it happens: no blocks, no damage or knockback, no sound, particles or game event. Before `explosion_prime`, which a cancel skips. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ExplosionStart {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void explosionStart(java.lang.Object explosion, java.lang.Boolean cancel, CallbackInfo ci);
}