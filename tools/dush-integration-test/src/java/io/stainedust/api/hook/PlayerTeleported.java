package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player a command teleported (NeoForge's `EntityTeleportEvent`, for a player): `/tp` and `/teleport`, inside their level or into another one. `from` and `to` are their feet before and after, `dimension` the level they are in now. Heard after the move has reached the player's state and their client (an inter-level teleport: when the new level is entered, before it has loaded around them), so it cannot stop it. The player's state is swapped in, so the helpers that read the acting player and `PlayerRef::tell` work. Once for each teleported player, on a server. Ender pearls and chorus fruit have their own hooks; a spectator's teleport menu is not heard yet; portals and respawns are not teleports here.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerTeleported {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerTeleported(java.math.BigInteger player, java.lang.String name, java.lang.Object from, java.lang.Object to, java.lang.String dimension, CallbackInfo ci);
}