package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `LiquidBlockContainer.canPlaceLiquid`: may the block at `pos` take `fluid`? The first answering `BlockPart` returns `Some(true)` to accept as a container on any template, or `Some(false)` to refuse as a container. `None` leaves it to the next part, then to the template. A bucket may still replace a replaceable block, or try the block beside the hit. A player's bucket lends that player as `user`, including during client prediction. The fluid utility lends its optional player; dispensers and spreading fluid lend `None`. The host is read-only on both sides. Answer from its reads, not from side effects.
 */
public final class CanPlaceLiquid {
    public static final String ID = "can_place_liquid";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private CanPlaceLiquid() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
