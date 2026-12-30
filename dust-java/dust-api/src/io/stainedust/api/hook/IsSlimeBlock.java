package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the block state this part is attached to counts as a slime block to a piston (`IBlockExtension.isSlimeBlock`, which `PistonStructureResolver` asks wherever it tells slime from honey): set `slime` to decide. `slime` starts with vanilla's answer, true for `minecraft:slime_block` only. The structure resolver reads it for the one pair that never sticks, slime beside honey, so a block answering true is held apart from honey as slime is; stickiness itself is `is_sticky_block`'s. Asked on an authoritative server while a piston resolves its structure: answer from the state, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class IsSlimeBlock {
    public static final String ID = "is_slime_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private IsSlimeBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
