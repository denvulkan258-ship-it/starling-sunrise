package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Sunrise hook: {@code player_inventory_ops_note0}.
 */
public final class PlayerInventoryOpsNote0 {
    public static final String ID = "player_inventory_ops_note0";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private PlayerInventoryOpsNote0() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
