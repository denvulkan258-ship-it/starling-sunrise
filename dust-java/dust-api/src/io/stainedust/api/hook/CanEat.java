package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Player.canEat`, from `Consumable.canConsume` when eating starts and block interaction eligibility for cake and candle cake. `player` is the eater: the acting server player (including a LAN guest) or the local player whose use the client predicts. Read their effects through `host.living(player.entity())`. For food items, `stack` is the food being consumed. For cake and candle cake, `stack` is `None` regardless of the held item. Vanilla computes eligibility with always-eat false for cake, or the stack's food component for food. `vanilla_can_eat` is that answer (creative, always-eat, or hungry). Answer `Some(false)` to refuse the food, `Some(true)` to let a full player eat; `can_eat` left `None` keeps `vanilla_can_eat`. Both sides (the client starts eating as the server does), so answer from the stack and the player alone. Not asked without a resident eater or an open lifecycle epoch; vanilla's answer stands during those world/login lifecycle gaps.
 */
public final class CanEat {
    public static final String ID = "can_eat";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:CanEatEvent";

    private CanEat() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
