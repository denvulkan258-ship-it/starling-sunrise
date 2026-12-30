package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A chunk snapshot has been captured on the owning server thread, before background encoding. The callback runs on that server thread. `data` belongs only to that snapshot: typed edits change the disk record, never the live chunk. Exactly once per captured record, for full and proto chunks alike. The restricted Host cannot resolve live chunks or mutate the world; `host.job()` borrows the owning level's identity and this record's metadata. A failed job, including invalid or over-budget disk NBT, retains its snapshot and the prior disk record. After a callback panics or hits a codec error, later listeners still run on the last accepted envelopes, but the job cannot publish. A phase refusal discards only that callback's proposal; only a panic disables a callback for this hook for the session.
 */
public final class ChunkDataSave {
    public static final String ID = "chunk_data_save";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ChunkDataSaveEvent";

    private ChunkDataSave() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
