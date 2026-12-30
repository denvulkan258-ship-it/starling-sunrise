package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Chunk `chunk` (`[x, z]`, in chunks) of `dimension` came into this client's level from the server (NeoForge's `ChunkEvent.Load` on the client, whose `isNewChunk` is always false there): once per chunk packet the client adopts, after the column and its block entities are in the level, so a listener reads its blocks through `ClientHost`. A column the server sends again while it is resident is told again. Only on a client of a server, a LAN guest included; an integrated world's own chunks have the server's `chunk_load`. Client-side.
 */
public final class ClientChunkLoad {
    public static final String ID = "client_chunk_load";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientChunkLoadEvent";

    private ClientChunkLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
