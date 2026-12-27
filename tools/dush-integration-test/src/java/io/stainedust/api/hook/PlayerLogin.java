package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player whose login the server has accepted (NeoForge's `PlayerNegotiationEvent` stage): the name, whitelist, ban and server-full checks have passed and the player holds a place, but their saved state is not loaded and they are not placed in a level yet. Set `cancel` to refuse them: they are disconnected with `reason` (a plain "Disconnected" if it is left unset) and nothing else of the join (the join message, `player_logged_in`) happens. Once for each player who joins, on a server. The player is not placed yet and their client has no world to show a message in, so no player's state is swapped in and `PlayerRef::tell` reaches nobody: the refusal `reason` is the answer. The checks that need no mod (name, whitelist, bans, a full server, the proxy's forwarding) refuse earlier, on the connection, and this hook does not hear those players.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerLogin {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerLogin(java.math.BigInteger player, java.lang.String name, java.lang.Boolean cancel, java.util.Optional<java.lang.Object> reason, CallbackInfo ci);
}