package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The chunk holding this mod block entity is unloading (`IBlockEntityExtension.onChunkUnloaded`): told once for each of its mod block entities, on each side that holds a copy of it, before the copy is dropped. `pos` is where it stands, `block_entity` its handle (the one `host.block_entity` gave while it was loaded) and `entity` its data. Release what your mod keeps for it here. Use the borrowed `entity` to read its data while the row leaves the world; the handle identifies it, but need not resolve through the Host during eviction. As with `chunk_unload`, changes made in it aren't saved: the chunk was saved before it unloads. Not told when the world closes, or on a client when its level goes (a respawn, a dimension change, leaving).
 */
@SideAnnotation(Side.BOTH)
public interface OnChunkUnloaded {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onChunkUnloaded(java.lang.Object pos, java.lang.Object blockentity, java.lang.Object entity, CallbackInfo ci);
}