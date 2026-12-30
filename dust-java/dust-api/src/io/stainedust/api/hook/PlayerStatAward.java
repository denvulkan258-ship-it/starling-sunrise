package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A statistic is about to be awarded to a server player, before its count and scoreboard criteria change. `stat_type` and `stat` are ids such as `minecraft:mined` and `minecraft:stone`, and `value` the amount. All three may be rewritten; ids must use their canonical namespaced spelling. Unknown types or entries, noncanonical ids and negative amounts are refused together, warning once and keeping the entire original award. Set `cancel` to award nothing. Server-side. Ordinary interactions fire at vanilla's award point; inside a transaction, the award and this hook wait until the outermost successful commit, after tentative world and inventory writes.
 */
public final class PlayerStatAward {
    public static final String ID = "player_stat_award";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerStatAwardEvent";

    private PlayerStatAward() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
