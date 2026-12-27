package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` (`name`) changed dimension (NeoForge's `PlayerChangedDimensionEvent`): `from` and `to` are dimension ids (`minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`). Fires once a cross-dimension teleport lands: a Nether or End portal (including travel on a vehicle and later End portal exits), or a command such as `/execute in ... run tp`. The destination level is in place and the player's state is swapped in, so `host.players().acting_player()` and `PlayerRef::tell` reach them. Runs on the logical server, not the client. Does not fire for a move within a level, a player who leaves before arrival, or a replacement created by respawn, even in another level. Use `player_respawned` for respawns after death or after the End credits.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerChangedDimension {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerChangedDimension(java.math.BigInteger player, java.lang.String name, java.lang.String from, java.lang.String to, CallbackInfo ci);
}