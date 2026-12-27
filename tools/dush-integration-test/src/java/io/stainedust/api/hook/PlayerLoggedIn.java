package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` (`name`) joined the game (NeoForge's `PlayerLoggedInEvent`): placed in the world and listed in `host.players().server_players()`, so `PlayerRef::send_payload` reaches them. Once a join, with no player's state swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerLoggedIn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerLoggedIn(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}