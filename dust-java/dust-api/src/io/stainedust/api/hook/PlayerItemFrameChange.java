package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player changed an item frame after its contents or rotation changed. `action` is `put`, `rotate`, `remove_item` or `break`; `item` is empty when no item remains, and `rotation` is the resulting step. Server-side.
 */
public final class PlayerItemFrameChange {
    public static final String ID = "player_item_frame_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerItemFrameChangeEvent";

    private PlayerItemFrameChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
