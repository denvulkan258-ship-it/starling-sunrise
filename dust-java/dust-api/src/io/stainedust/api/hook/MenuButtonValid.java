package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether this menu's owner accepts a button id before `menu_button` runs. The owner chooses the ids for its own menu; there is no shared numeric range. Leave `accepted` false for ids the active menu does not support.
 */
public final class MenuButtonValid {
    public static final String ID = "menu_button_valid";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "MenuPart";
    public static final String EVENT = "event:MenuButtonValidEvent";

    private MenuButtonValid() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
