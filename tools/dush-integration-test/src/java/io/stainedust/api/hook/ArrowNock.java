package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player is about to nock `bow` with `hand` (`BowItem.use`, NeoForge's `ArrowNockEvent`): `has_ammo` is whether `getProjectile` found ammunition or the player is in creative. Set `cancel` to fail the use.
 */
@SideAnnotation(Side.SERVER)
public interface ArrowNock {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void arrowNock(java.math.BigInteger player, java.lang.String name, java.lang.Object bow, java.lang.Object hand, java.lang.Boolean hasammo, java.lang.Boolean cancel, CallbackInfo ci);
}