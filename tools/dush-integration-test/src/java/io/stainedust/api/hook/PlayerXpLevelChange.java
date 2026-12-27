package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's level is about to change through `Player.giveExperienceLevels`: once per level gained or lost by points, and for the anvil, the enchanting table's debit, `/experience add ... levels` and `PlayerRef::give_levels`. Absolute `setExperienceLevels` writes do not ask. Change `levels`, or set `cancel` to leave the level unchanged. The player's state is swapped in, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerXpLevelChange {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerXpLevelChange(java.math.BigInteger player, java.lang.String name, java.lang.Integer levels, java.lang.Boolean cancel, CallbackInfo ci);
}