package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player changed a beacon's selected effects, after they were stored. Each selected effect is an `Option<EffectKey>`; None means no effect. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerChangeBeaconEffect {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerChangeBeaconEffect(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.util.Optional<java.lang.Object> primary, java.util.Optional<java.lang.Object> secondary, CallbackInfo ci);
}