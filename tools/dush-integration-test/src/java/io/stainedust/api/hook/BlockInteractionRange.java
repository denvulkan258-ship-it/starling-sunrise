package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the player `player` (by UUID) may reach the block at `pos`: vanilla's `Player.isWithinBlockInteractionRange(pos, buffer)`, their eyes within their `block_interaction_range` plus `buffer` of the block. `within` arrives with vanilla's answer; set it to `true` to let the player act on a block further away, such as the blocks a remote-access block reaches, or to `false` to keep them from a block in reach. Asked on the server at: a use, a break or a pick-block request (`buffer` 1); the still-valid check of an open container, crafting table, station or lectern menu, and of a sign being edited or a lectern's book being read (`buffer` 4). A use's other checks (the hit point within a block of the block's centre, spawn protection, the world border) still apply. Asked often, for every player with a menu open: answer from what you already hold. NeoForge has no event for this.
 */
@SideAnnotation(Side.SERVER)
public interface BlockInteractionRange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockInteractionRange(java.math.BigInteger player, java.lang.Object pos, java.lang.Double buffer, java.lang.Boolean within, CallbackInfo ci);
}