package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server lightning bolt is about to be created. `cause` is `weather`, `trident`, `command` or `mod` (a native mod's `strike_lightning`); `player` is the responsible player when known. A bolt a monster spawner makes from its spawn data does not fire it. Set `cancel` to prevent the bolt and its effects.
 */
@SideAnnotation(Side.SERVER)
public interface LightningStrike {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void lightningStrike(java.util.Optional<java.math.BigInteger> player, java.lang.Object pos, java.lang.String cause, java.lang.Boolean cancel, CallbackInfo ci);
}