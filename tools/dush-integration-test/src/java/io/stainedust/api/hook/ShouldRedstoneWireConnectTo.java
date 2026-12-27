package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockBehaviour.shouldRedstoneWireConnectTo`: set `connected` to say whether redstone wire connects to the block `state` at `pos`. `direction` points from the wire toward the neighbouring block, or is None when the wire asks about the block above or below. `connected` holds vanilla's answer: change it when the block is yours. Asked whenever wire settles its shape: answer from `state` and `pos` without touching the world. When the answer changes, and once the wire is placed, update its neighbours (`level.update_neighbors`). Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface ShouldRedstoneWireConnectTo {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void shouldRedstoneWireConnectTo(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> direction, java.lang.Boolean connected, CallbackInfo ci);
}