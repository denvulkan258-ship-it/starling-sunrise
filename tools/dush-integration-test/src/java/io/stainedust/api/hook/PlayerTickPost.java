package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After a player's tick on both logical sides (NeoForge 26.3 `PlayerTickEvent.Post`). Non-cancellable. On the client, fires through death tick 20, but not after the local player is removed. `player` is the same identity as in `player_tick_pre`; on the server their state is acting. Runs after body work and server-side item, arrow and XP pickups, so reads see the completed tick. Client reads see only the state available to that client, not future server updates. On the server, neither player tick hook fires for a spectator whose bounds touch an unloaded chunk; that player's body tick is skipped.
 */
@SideAnnotation(Side.BOTH)
public interface PlayerTickPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerTickPost(java.lang.Object player, CallbackInfo ci);
}