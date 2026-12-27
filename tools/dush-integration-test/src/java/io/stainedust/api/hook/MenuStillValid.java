package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether a player's mod menu stays open (`AbstractContainerMenu.stillValid`). Asked on the server each tick the menu is open and before processing a matching non-spectator container click. If `menu_clicked` listeners run and leave the menu open and the default unhandled, this check runs again before the default action. `pos` is the backing block's position, or `None` for a blockless menu even if its opener supplied a position for the client's screen. `opening_item` is present when the opener supplied a hand; its `stack_matches` says whether that hand holds the same item with the same components as at open (count ignored). Neither affects the initial validity answer. `valid` starts true without a backing block; for a block menu it is whether `eye` is within the player's block interaction range plus 4 of each backing block. Set it to keep the menu open or close it. Vanilla menu types are never asked, and a menu whose block entity is gone closes without asking. Answer from the event and loop context alone.
 */
@SideAnnotation(Side.SERVER)
public interface MenuStillValid {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void menuStillValid(java.math.BigInteger player, java.lang.String menu, java.util.Optional<java.lang.Object> pos, java.lang.Object eye, java.util.Optional<java.lang.Object> openingitem, java.lang.Boolean valid, CallbackInfo ci);
}