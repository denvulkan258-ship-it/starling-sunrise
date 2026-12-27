package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A tool is about to transform a block. Cancel or replace the final state; `None` suppresses the transformation. The block's own `tool_modified_state` part answers first, and a block whose part cancelled the action never reaches this hook.
 */
@SideAnnotation(Side.BOTH)
public interface BlockToolModification {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockToolModification(java.lang.Object stack, java.lang.Object tool, java.util.Optional<java.lang.Object> finalstate, java.lang.Boolean cancel, CallbackInfo ci);
}