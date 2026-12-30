package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `dimension`'s level closed (NeoForge's `LevelEvent.Unload`, posted after `level.close()` in `MinecraftServer.stopServer`): drop what the mod kept for it. Fires when an explicitly unloaded runtime level closes or during `MinecraftServer.stopServer`'s per-level close loop (in creation order, after network shutdown, player save/disconnect, and a successful final world save), only after that level's own close (`save.flush()`) succeeds. Idle non-Overworld levels evict chunks/entities without closing or firing `level_unload`. If the final world save fails/panics or a level's own close fails, its `level_unload` does not fire; `server_stopped` still fires unconditionally after retiring storage. Don't read its blocks. Server-side.
 */
public final class LevelUnload {
    public static final String ID = "level_unload";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LevelUnloadEvent";

    private LevelUnload() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
