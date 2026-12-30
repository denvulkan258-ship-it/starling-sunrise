package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the block state this part is attached to is sticky to a piston (`IBlockExtension.isStickyBlock`): set `sticky` to decide. `sticky` starts with vanilla's answer, true for `minecraft:slime_block` and `minecraft:honey_block`. A sticky block pulls along the blocks beside it that `can_stick_to` lets it hold, so a piston moving one drags its neighbours, and a structure of them moves as one (still at most twelve blocks). A block that is not sticky still moves with a sticky neighbour that holds on to it, because sticking needs one sticky side. Asked on an authoritative server while a piston resolves its structure: answer from the state, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class IsStickyBlock {
    public static final String ID = "is_sticky_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private IsStickyBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
