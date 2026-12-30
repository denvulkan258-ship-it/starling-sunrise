package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A block of `state` was just written into the level on an authoritative server (`BlockBehaviour.onPlace`, called from `LevelChunk.setBlockState`). It is heard for every write that sets a new state and does not skip it: a player's placement, `/setblock`, `/fill`, a structure, a piston landing a block. `old_state` is the state the write replaced (the same block when only a property changed) and `moved_by_piston` says the write came from a piston. A write whose flags skip `onPlace` (`Block.UPDATE_SKIP_ON_PLACE`), and one whose block was already replaced again by the removal of the old state, are not heard. State IDs are valid in this level's registries for this call. The host is the level writer `neighbor_changed` gets: a part may read its inputs (`signal`, `has_neighbor_signal`), schedule its tick and set blocks, as `CopperBulbBlock` does through `checkAndFlip` (`level.setBlockAndUpdate`). A write goes through the level's ticks, so its neighbour updates run as vanilla's do, before the rest of the write that delivered this call. The part runs before the block's own `onPlace` handling, which then runs with the state it was called with. Dispatched only to the parts on the placed state.
 */
public final class OnPlace {
    public static final String ID = "on_place";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private OnPlace() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
