package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The tint sources of blocks (NeoForge's `RegisterColorHandlersEvent.BlockTintSources`, vanilla's `BlockColors.register`): `register(layers, blocks)`, and a model face with `tintindex` i is multiplied by layer i of its block's list; a face past the list is not tinted. A layer is one of vanilla's sources (`VanillaTint`) or the mod's own `BlockTintSource`. Blocks are ids, a mod's or vanilla's, and a later registration for a block replaces the earlier one, vanilla's own colours included. Asked once at start on the client, before resources load; every resource load, a pack reload included, applies the registrations again. An id no block has is logged and skipped. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
@SideAnnotation(Side.BOTH)
public interface Color {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void color(java.lang.Object state, java.lang.Object metadata, CallbackInfo ci);
}