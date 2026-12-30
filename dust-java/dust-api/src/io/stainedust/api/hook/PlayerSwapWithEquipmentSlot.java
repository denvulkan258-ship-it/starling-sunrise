package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player swapped their main and off hands, after both inventory slots changed. Server-side.
 */
public final class PlayerSwapWithEquipmentSlot {
    public static final String ID = "player_swap_with_equipment_slot";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerSwapWithEquipmentSlotEvent";

    private PlayerSwapWithEquipmentSlot() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
