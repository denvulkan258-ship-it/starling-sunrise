package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The mod block entity has been added to its level, with saved data already applied, before its first tick (`IBlockEntityExtension.onLoad`). Fires once for each instance on both logical sides, including placement. A chunk loaded again creates new instances and calls this hook again. On a server, `block_entity_load_additional` reports the saved-data application first. `event.subject` is a [`BlockEntitySideScope`](mod_api::BlockEntitySideScope): `Server(scope)` lends a mutable [`BlockEntityView`](mod_api::BlockEntityView) and `&mut dyn ServerHost` sequentially, while `Client(scope)` lends a read-only [`BlockEntityReadView`](mod_api::BlockEntityReadView) and `&mut dyn ClientHost` sequentially. `block_entity_save_additional` is the separate server-side serialization hook.
 */
@SideAnnotation(Side.BOTH)
public interface BlockEntityOnLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockEntityOnLoad(java.lang.Object id, java.lang.Object subject, CallbackInfo ci);
}