package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a player's tick on both logical sides (NeoForge 26.3 `PlayerTickEvent.Pre`). Non-cancellable. On the client, fires through death tick 20, but not after the local player is removed. `player` identifies the ticked player; on the server their state is acting. Fires before sleep, cooldowns and body work. Players still tick under `/tick freeze`, but not while the level is paused. On the server, neither player tick hook fires for a spectator whose bounds touch an unloaded chunk; that player's body tick is skipped.
 */
@SideAnnotation(Side.BOTH)
public interface PlayerTickPre {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerTickPre(java.lang.Object player, CallbackInfo ci);
}