package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server game rule `rule` (`minecraft:keep_inventory`) was set to `value` (`GameRuleChangedEvent`, from `GameRules.set` with a server: `/gamerule`, the game rules screen, the management protocol, a test environment, `server.properties`). `actor` is the `PlayerRef` when a player caused the change. `level.visit_game_rules(host, &mut visit)` on any server level visits the available rules, including the new value. Server-side.
 */
public final class GameRuleChanged {
    public static final String ID = "game_rule_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:GameRuleChangedEvent";

    private GameRuleChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
