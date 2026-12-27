package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The block at `pos` in `dimension` went from `old` to `new` in this client's level (vanilla's `Level.setBlock` on a `ClientLevel`), after the write: the level already reads `new`. Told once per block whose state changed, on every route a client writes a block by: the server's block update, each block of its batched section update, the client's own predictions (a break, a placement, a use; `predicted` is true) and their reconciliation when the server acknowledges them (a refused prediction comes back, `predicted` false). A write that keeps the state is not told, and neither is a server update held under a pending prediction until the acknowledgement applies it. Whole columns arriving and leaving are `client_chunk_load` and `client_chunk_unload`. Only on a client of a server, a LAN guest included, and without a server-side mod; an integrated world's own blocks are the server's `block_changed`. A level a server opens for viewing (`sunrise:levels`) is not told. Client-side; with no listener a write costs one flag check. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientBlockChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientBlockChanged(java.lang.String dimension, java.lang.Object pos, java.lang.Object old, java.lang.Object _new, java.lang.Boolean predicted, CallbackInfo ci);
}