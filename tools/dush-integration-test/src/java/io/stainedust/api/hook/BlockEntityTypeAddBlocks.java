package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Extend existing types' valid blocks (NeoForge `BlockEntityTypeAddBlocksEvent`). Fired after content declarations, before worlds load. `event.types` is the list of registered types. Use `event.modify(kind, blocks)` for a direct addition, or `event.modify_matching(predicate, blocks)` for all matching registered keys. Neither changes the block's factory or ticker. Duplicate additions are harmless; unknown keys or incompatible classes fail startup. Existing sign-template memberships remain valid without a listener. Blocks must share the common vanilla superclass of the type's existing blocks.
 */
@SideAnnotation(Side.BOTH)
public interface BlockEntityTypeAddBlocks {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void blockEntityTypeAddBlocks(java.lang.Object types, java.util.List<io.stainedust.api.tuple.Pair<java.lang.Object,java.lang.Object>> additions, CallbackInfo ci);
}