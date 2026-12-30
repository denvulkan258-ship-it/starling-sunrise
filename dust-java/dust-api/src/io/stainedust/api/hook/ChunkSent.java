package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `chunk`'s packet went to `player` (NeoForge's `ChunkWatchEvent.Sent`, at the end of `PlayerChunkSender.sendChunk`), after `chunk_watch`, so a mod can send its own data for the chunk now. Told after the server's network step for the level, with the state after that step, as `chunk_watch`. Server-side.
 */
public final class ChunkSent {
    public static final String ID = "chunk_sent";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ChunkSent() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
