package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The tint sources of blocks (NeoForge's `RegisterColorHandlersEvent.BlockTintSources`, vanilla's `BlockColors.register`): `register(layers, blocks)`, and a model face with `tintindex` i is multiplied by layer i of its block's list; a face past the list is not tinted. A layer is one of vanilla's sources (`VanillaTint`) or the mod's own `BlockTintSource`. Blocks are ids, a mod's or vanilla's, and a later registration for a block replaces the earlier one, vanilla's own colours included. Asked once at start on the client, before resources load; every resource load, a pack reload included, applies the registrations again. An id no block has is logged and skipped. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
public final class Color {
    public static final String ID = "color";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private Color() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
