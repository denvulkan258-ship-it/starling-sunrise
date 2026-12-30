package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A tool is about to transform a block. Cancel or replace the final state; `None` suppresses the transformation. The block's own `tool_modified_state` part answers first, and a block whose part cancelled the action never reaches this hook.
 */
public final class BlockToolModification {
    public static final String ID = "block_tool_modification";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockToolModificationEvent";

    private BlockToolModification() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
