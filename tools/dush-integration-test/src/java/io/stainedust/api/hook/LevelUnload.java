package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `dimension`'s level closed (NeoForge's `LevelEvent.Unload`, posted after `level.close()` in `MinecraftServer.stopServer`): drop what the mod kept for it. Fires when an explicitly unloaded runtime level closes or during `MinecraftServer.stopServer`'s per-level close loop (in creation order, after network shutdown, player save/disconnect, and a successful final world save), only after that level's own close (`save.flush()`) succeeds. Idle non-Overworld levels evict chunks/entities without closing or firing `level_unload`. If the final world save fails/panics or a level's own close fails, its `level_unload` does not fire; `server_stopped` still fires unconditionally after retiring storage. Don't read its blocks. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface LevelUnload {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void levelUnload(java.lang.String dimension, CallbackInfo ci);
}