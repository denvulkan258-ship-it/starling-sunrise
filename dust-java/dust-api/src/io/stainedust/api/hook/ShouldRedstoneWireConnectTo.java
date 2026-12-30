package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockBehaviour.shouldRedstoneWireConnectTo`: set `connected` to say whether redstone wire connects to the block `state` at `pos`. `direction` points from the wire toward the neighbouring block, or is None when the wire asks about the block above or below. `connected` holds vanilla's answer: change it when the block is yours. Asked whenever wire settles its shape: answer from `state` and `pos` without touching the world. When the answer changes, and once the wire is placed, update its neighbours (`level.update_neighbors`). Authoritative servers only.
 */
public final class ShouldRedstoneWireConnectTo {
    public static final String ID = "should_redstone_wire_connect_to";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private ShouldRedstoneWireConnectTo() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
