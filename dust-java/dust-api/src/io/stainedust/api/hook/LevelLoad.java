package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `dimension`'s level opened on the server (NeoForge's `LevelEvent.Load`, posted in `MinecraftServer.createLevels`): before any of its chunks (`chunk_load`), so a mod sets up what it keeps for the level here. At startup the Overworld fires first, before its initial world spawn is chosen; the remaining levels follow the configured `LEVEL_STEM` registry traversal. Do not assume any particular order among them. Each fires before the next level is available. Idle column eviction leaves the level open: it does not fire `level_unload`, and revisiting that level does not fire `level_load` again. Explicitly opened runtime levels can fire this while parked: `event.dimension` names the opened level, not the Host's current level. Server-side.
 */
public final class LevelLoad {
    public static final String ID = "level_load";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LevelLoadEvent";

    private LevelLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
