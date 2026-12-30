package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether a player's mod menu stays open (`AbstractContainerMenu.stillValid`). Asked on the server each tick the menu is open and before processing a matching non-spectator container click. If `menu_clicked` listeners run and leave the menu open and the default unhandled, this check runs again before the default action. `pos` is the backing block's position, or `None` for a blockless menu even if its opener supplied a position for the client's screen. `opening_item` is present when the opener supplied a hand; its `stack_matches` says whether that hand holds the same item with the same components as at open (count ignored). Neither affects the initial validity answer. `valid` starts true without a backing block; for a block menu it is whether `eye` is within the player's block interaction range plus 4 of each backing block. Set it to keep the menu open or close it. Vanilla menu types are never asked, and a menu whose block entity is gone closes without asking. Answer from the event and loop context alone.
 */
public final class MenuStillValid {
    public static final String ID = "menu_still_valid";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "MenuPart";
    public static final String EVENT = "event:MenuStillValidEvent";

    private MenuStillValid() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
