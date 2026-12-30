package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` started watching `chunk` (NeoForge's `ChunkWatchEvent.Watch`): the chunk came into their view and goes to their client, once until `chunk_unwatch`. Vanilla tells it as the chunk is queued (`ChunkMap.markChunkPendingToSend`); Sunrise picks a chunk only as it sends it, so this comes just before `chunk_sent` for the same chunk. Told after the server's network step for the level, and a handler sees the state after that step; the order per player and chunk is vanilla's. Server-side.
 */
public final class ChunkWatch {
    public static final String ID = "chunk_watch";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ChunkWatch() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
