package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Block `block` at `pos` opens its mod menu type `menu` for server player `player`: set `data` to hand the menu's screen bytes of your own (a machine's tier, mode or recipes), up to the negotiated envelope budget (vanilla's 1 MiB clientbound custom payload limit minus up to 29 bytes), which the client reads only from `MenuScreenOpen::extra` during construction (NeoForge's `openMenu` with an extra-data writer). Oversize data is logged and refuses the menu open. For live values use the menu's data slots (`MenuScreenFrame::data` on the client). The first mod to set `data` wins, so answer only for your blocks. The player's state is not swapped in.
 */
public final class MenuExtraData {
    public static final String ID = "menu_extra_data";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:MenuExtraDataEvent";

    private MenuExtraData() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
