package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A statistic is about to be awarded to a server player, before its count and scoreboard criteria change. `stat_type` and `stat` are ids such as `minecraft:mined` and `minecraft:stone`, and `value` the amount. All three may be rewritten; ids must use their canonical namespaced spelling. Unknown types or entries, noncanonical ids and negative amounts are refused together, warning once and keeping the entire original award. Set `cancel` to award nothing. Server-side. Ordinary interactions fire at vanilla's award point; inside a transaction, the award and this hook wait until the outermost successful commit, after tentative world and inventory writes.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerStatAward {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerStatAward(java.math.BigInteger player, java.lang.String name, java.lang.String stattype, java.lang.String stat, java.lang.Integer value, java.lang.Boolean cancel, CallbackInfo ci);
}