package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A menu's owner teardown (`AbstractContainerMenu.removed`): the player closed it, walked out of reach, died, changed level, opened another menu, or left. Routed to the `MenuPart` owning `menu` (or `block` for a stock menu opened by a mod block). `player` is the live player handle when available, or `None` if the player is already gone (for example when a deferred teardown runs after disconnect). `uuid` always identifies the player whose menu closed, and `window` is the closed container id. `opening_hand` is the hand the opener supplied, if any. `owned_slots` contains the transient container's detached final values in slot order, or an empty slice when there was no such container; those stacks are not returned or dropped as entities by the game. The menu's transient storage is already detached before this callback runs, and `player_container_close` follows once teardown finishes. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MenuRemoved {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void menuRemoved(java.lang.String menu, java.util.Optional<java.lang.String> block, java.util.Optional<java.lang.Object> player, java.math.BigInteger uuid, java.lang.Integer window, java.util.Optional<java.lang.Object> openinghand, java.lang.Object ownedslots, CallbackInfo ci);
}