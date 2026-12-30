package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Extend existing types' valid blocks (NeoForge `BlockEntityTypeAddBlocksEvent`). Fired after content declarations, before worlds load. `event.types` is the list of registered types. Use `event.modify(kind, blocks)` for a direct addition, or `event.modify_matching(predicate, blocks)` for all matching registered keys. Neither changes the block's factory or ticker. Duplicate additions are harmless; unknown keys or incompatible classes fail startup. Existing sign-template memberships remain valid without a listener. Blocks must share the common vanilla superclass of the type's existing blocks.
 */
public final class BlockEntityTypeAddBlocks {
    public static final String ID = "block_entity_type_add_blocks";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockEntityTypeAddBlocksEvent";

    private BlockEntityTypeAddBlocks() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
