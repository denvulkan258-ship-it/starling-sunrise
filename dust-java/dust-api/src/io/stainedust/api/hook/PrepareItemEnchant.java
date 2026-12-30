package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Enchanting offers were calculated for a server player at `pos`. Change `costs` before they are sent to the menu.
 */
public final class PrepareItemEnchant {
    public static final String ID = "prepare_item_enchant";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PrepareItemEnchantEvent";

    private PrepareItemEnchant() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
