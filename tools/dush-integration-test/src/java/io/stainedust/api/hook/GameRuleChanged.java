package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server game rule `rule` (`minecraft:keep_inventory`) was set to `value` (`GameRuleChangedEvent`, from `GameRules.set` with a server: `/gamerule`, the game rules screen, the management protocol, a test environment, `server.properties`). `actor` is the `PlayerRef` when a player caused the change. `level.visit_game_rules(host, &mut visit)` on any server level visits the available rules, including the new value. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface GameRuleChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void gameRuleChanged(java.lang.String rule, java.lang.Object value, java.util.Optional<java.lang.Object> actor, CallbackInfo ci);
}