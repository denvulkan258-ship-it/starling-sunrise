package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` stopped watching `chunk` (NeoForge's `ChunkWatchEvent.UnWatch`, `ChunkMap.dropChunk`): it left their view, or they leave the level (through a portal or a teleport, or respawning) or the server. Once for each chunk `chunk_watch` told of. After a disconnect the player handle no longer reads. Told after the server's network step for the level, with the state after that step, as `chunk_watch`. Not told when the server stops. Server-side.
 */
public final class ChunkUnwatch {
    public static final String ID = "chunk_unwatch";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ChunkUnwatch() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
