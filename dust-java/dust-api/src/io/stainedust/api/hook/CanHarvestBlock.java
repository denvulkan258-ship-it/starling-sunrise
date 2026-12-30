package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the player `player`'s tool harvests the block `state` at `pos` (`IBlockExtension.canHarvestBlock`, what `Player.hasCorrectToolForDrops` asks of the block). `can_harvest` starts with vanilla's answer: false for a block that needs a tool the player's held item is not, true otherwise. Set it for your own block; false breaks the block and drops nothing, and the dig is slowed as vanilla slows a wrong tool. The part answers first and the global `player_harvest_check` hears the result, so a mod reacting to every block still has the last word. Asked wherever the harvest rule is: the dig's progress (both sides, so a client predicts it), the break and a door's break.
 */
public final class CanHarvestBlock {
    public static final String ID = "can_harvest_block";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private CanHarvestBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
