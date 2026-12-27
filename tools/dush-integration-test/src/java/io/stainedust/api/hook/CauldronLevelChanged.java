package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, a cauldron at `pos` is about to change fill level from `from_level` to `to_level` for `reason`. Set `cancel` to leave it unchanged. For `extinguishing` (a burning entity in a water or powder snow cauldron), the game checks after the hook returns without cancelling that the block at `pos` still has the block id and properties it judged; if not, the block is not changed.
 */
@SideAnnotation(Side.SERVER)
public interface CauldronLevelChanged {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void cauldronLevelChanged(java.lang.Object dimension, java.util.Optional<java.math.BigInteger> player, java.lang.Object pos, java.lang.Integer fromlevel, java.lang.Integer tolevel, java.lang.String reason, java.lang.Boolean cancel, CallbackInfo ci);
}