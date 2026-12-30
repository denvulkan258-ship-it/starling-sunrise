package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The disk record's attachments have decoded, before the chunk is published. Runs on the owning server thread with a restricted Host. Read and edit `data` through its typed methods and borrow captured metadata from `host.job()`. Missing records and proto-to-full promotion do not fire this hook. Codec and key errors refuse only that operation. A listener that panics loses only its edits and is disabled for this hook for the session. Other listeners' edits still publish.
 */
public final class ChunkDataLoad {
    public static final String ID = "chunk_data_load";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ChunkDataLoadEvent";

    private ChunkDataLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
