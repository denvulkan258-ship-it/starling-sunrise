package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A client tick of this client's copy of the mod block entity (`ClientLevel.tickBlockEntities`), when its type is yours and its registered type's ticker accepts this state on the client: once per client tick while the level runs, in vanilla's ticker order among the others, whether or not the copy is drawn. `event.subject` is a [`BlockEntityClientScope`](mod_api::BlockEntityClientScope): borrow a read-only [`BlockEntityReadView`](mod_api::BlockEntityReadView) through `with_view` for the resident copy's handle, position, level, block state, data slots, item slots and merged NBT (`block_entity_update_tag`), and borrow `ClientHost` sequentially through `host()` to start, stop and fade sounds or add particles. Never called on a server, and never again for a copy removed or whose chunk unloaded.
 */
@SideAnnotation(Side.CLIENT)
public interface BlockEntityClientTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockEntityClientTick(java.lang.Object subject, CallbackInfo ci);
}