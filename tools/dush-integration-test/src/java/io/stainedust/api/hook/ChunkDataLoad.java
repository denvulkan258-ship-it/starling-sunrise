package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The disk record's attachments have decoded, before the chunk is published. Runs on the owning server thread with a restricted Host. Read and edit `data` through its typed methods and borrow captured metadata from `host.job()`. Missing records and proto-to-full promotion do not fire this hook. Codec and key errors refuse only that operation. A listener that panics loses only its edits and is disabled for this hook for the session. Other listeners' edits still publish.
 */
@SideAnnotation(Side.SERVER)
public interface ChunkDataLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chunkDataLoad(java.lang.Object data, CallbackInfo ci);
}