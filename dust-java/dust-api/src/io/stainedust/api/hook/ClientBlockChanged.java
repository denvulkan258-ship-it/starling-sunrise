package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The block at `pos` in `dimension` went from `old` to `new` in this client's level (vanilla's `Level.setBlock` on a `ClientLevel`), after the write: the level already reads `new`. Told once per block whose state changed, on every route a client writes a block by: the server's block update, each block of its batched section update, the client's own predictions (a break, a placement, a use; `predicted` is true) and their reconciliation when the server acknowledges them (a refused prediction comes back, `predicted` false). A write that keeps the state is not told, and neither is a server update held under a pending prediction until the acknowledgement applies it. Whole columns arriving and leaving are `client_chunk_load` and `client_chunk_unload`. Only on a client of a server, a LAN guest included, and without a server-side mod; an integrated world's own blocks are the server's `block_changed`. A level a server opens for viewing (`sunrise:levels`) is not told. Client-side; with no listener a write costs one flag check. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
public final class ClientBlockChanged {
    public static final String ID = "client_block_changed";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientBlockChangedEvent";

    private ClientBlockChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
