package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Heard before a non-spectator player's swap-hands action. The two mutable stacks start as the off-hand and main-hand stacks; the hands receive the listener's outputs unless it cancels. slots. Set `cancel` to keep the items where they are: the player's client is sent both slots again. The player's state is swapped in, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Once for each press, on a server: a LAN or dedicated server's players, the single-player owner and a LAN host. Not heard: the same swap made in an open inventory (hovering a slot and pressing the key, a menu click).
 */
public final class PlayerSwapHands {
    public static final String ID = "player_swap_hands";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerSwapHandsEvent";

    private PlayerSwapHands() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
