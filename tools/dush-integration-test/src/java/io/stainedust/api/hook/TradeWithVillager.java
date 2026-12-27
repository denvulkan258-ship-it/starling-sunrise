package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's take from a villager or wandering trader, once per trade, after its statistic and `villager_trade` criterion. `merchant` is the trader's entity id, `kind` its type, and `offer` the post-take snapshot: the use is counted and the result is what that iteration took. `host.players().acting_player()` names the player. This non-cancellable collect can edit the live offer for subsequent takes, including later iterations of the same shift-click or throw-all. It cannot change what the current iteration paid or received. The guest's whole result click and the listeners' transaction writes commit together. A listener unwind, an invalid offer answer, changed take preconditions, or an enclosing abort leaves no partial trade. A write through the `Host` to any player's inventory, cursor or menu storage makes the take stale.
 */
@SideAnnotation(Side.SERVER)
public interface TradeWithVillager {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void tradeWithVillager(java.lang.Integer merchant, java.lang.String kind, java.lang.Object offer, CallbackInfo ci);
}