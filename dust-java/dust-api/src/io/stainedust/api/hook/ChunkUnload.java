package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Chunk `chunk` of `dimension` left the world (NeoForge's `ChunkEvent.Unload`), including eviction of idle columns while the level remains open. Don't read its blocks. Its block entities are still there, but changes made in this hook aren't saved: as in vanilla, the chunk is saved before it unloads. Not told when the world closes, which `level_unload` and `server_stopping`/`server_stopped` tell. Server-side.
 */
public final class ChunkUnload {
    public static final String ID = "chunk_unload";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ChunkUnloadEvent";

    private ChunkUnload() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
