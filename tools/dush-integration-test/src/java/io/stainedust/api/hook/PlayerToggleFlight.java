package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player's client started (`flying`) or stopped flying (vanilla's `handlePlayerAbilities`, which honours it only for a player who may fly: creative or spectator), heard once for each change, on a server, with the player's state swapped in, so `PlayerRef::tell` and the other helpers reach them. The player is already flying or not as asked, as vanilla leaves them; set `cancel` to refuse it: they keep the state they had and the server sends their abilities back, as vanilla does for what it refuses, so the client lands or flies again. Only what a client asks for is heard: not the flight a game-mode change starts or ends (`/gamemode`), and not a LAN host's own player.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerToggleFlight {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerToggleFlight(java.math.BigInteger player, java.lang.String name, java.lang.Boolean flying, java.lang.Boolean cancel, CallbackInfo ci);
}