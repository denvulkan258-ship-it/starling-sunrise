package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's take from a villager or wandering trader, once per trade, after its statistic and `villager_trade` criterion. `merchant` is the trader's entity id, `kind` its type, and `offer` the post-take snapshot: the use is counted and the result is what that iteration took. `host.players().acting_player()` names the player. This non-cancellable collect can edit the live offer for subsequent takes, including later iterations of the same shift-click or throw-all. It cannot change what the current iteration paid or received. The guest's whole result click and the listeners' transaction writes commit together. A listener unwind, an invalid offer answer, changed take preconditions, or an enclosing abort leaves no partial trade. A write through the `Host` to any player's inventory, cursor or menu storage makes the take stale.
 */
public final class TradeWithVillager {
    public static final String ID = "trade_with_villager";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:TradeWithVillagerEvent";

    private TradeWithVillager() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
