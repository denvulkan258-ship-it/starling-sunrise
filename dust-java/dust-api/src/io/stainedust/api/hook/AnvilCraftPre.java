package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player took an anvil's result at `pos` (`AnvilCraftEvent.Pre`, matching NeoForge `AnvilMenu.onTake`), before the levels are charged, the inputs used up and the anvil worn. `inputs` borrows the input stacks, result and level cost (`xp_cost`) from before the take. Set `cancel` to return early before charging levels, consuming inputs, damaging the anvil or firing `anvil_craft_post`, without undoing the click's item move (the listener handles any post-processing itself).
 */
public final class AnvilCraftPre {
    public static final String ID = "anvil_craft_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AnvilCraftPreEvent";

    private AnvilCraftPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
