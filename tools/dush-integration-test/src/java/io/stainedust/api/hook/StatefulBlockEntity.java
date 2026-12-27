package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Opt a block with a registered block entity type into state-aware creation. Asked once per block when a level's immutable factory ownership table is built. Set true and never clear an earlier answer. For these blocks, `block_entity` receives the actual state and no answer creates no entity. Existing entities survive property changes within the same block.
 */
@SideAnnotation(Side.BOTH)
public interface StatefulBlockEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void statefulBlockEntity(java.lang.String block, java.lang.Boolean stateful, CallbackInfo ci);
}