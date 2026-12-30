package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A dispenser equipped `item` on the first eligible `target` in front of its block at `pos`. `target` is `player`, `mob` or `armor_stand`. The equip, item consumption, sound and game event have completed. Server-side.
 */
public final class BlockDispenseArmor {
    public static final String ID = "block_dispense_armor";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockDispenseArmorEvent";

    private BlockDispenseArmor() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
