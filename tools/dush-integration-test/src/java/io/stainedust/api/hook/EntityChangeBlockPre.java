package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An entity changes the block at `pos` from `from` to `to`, before its neighbour updates. `player` is the player whose landing changed it; `entity` and `kind` identify a mob for a mob's block-changing action. Cancel to keep `from`. Farmland landings use `farmland_trample` instead; `entity_change_block` observes a completed mob block change.
 */
@SideAnnotation(Side.SERVER)
public interface EntityChangeBlockPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void entityChangeBlockPre(java.util.Optional<java.math.BigInteger> player, java.util.Optional<java.lang.Integer> entity, java.lang.String kind, java.lang.Object pos, java.lang.Object from, java.lang.Object to, java.lang.Boolean cancel, CallbackInfo ci);
}