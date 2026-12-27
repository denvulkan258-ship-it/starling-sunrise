package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's experience level actually changed. A signed point grant reports once after it finishes, not once per level; level grants/debits and `ServerPlayer.setExperienceLevels` report their applied changes too. A canceled grant or a write of the same value is not reported.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerLevelChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerLevelChange(java.math.BigInteger player, java.lang.String name, java.lang.Integer from, java.lang.Integer to, CallbackInfo ci);
}