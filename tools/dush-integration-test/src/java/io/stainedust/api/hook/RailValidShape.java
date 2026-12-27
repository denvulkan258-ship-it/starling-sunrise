package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the rail `state` may take `shape` (`IBaseRailBlockExtension.isValidRailShape`), asked as it connects to its neighbours (`RailState`) before the shape is written. `valid` starts true when the rail's `shape` property has that value; set false to refuse it, and the rail keeps its current shape. A part can't make valid a shape the property lacks. Asked on an authoritative server: answer from the state and the shape, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface RailValidShape {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void railValidShape(java.lang.Object dimension, java.lang.Object state, java.lang.Object shape, java.lang.Boolean valid, CallbackInfo ci);
}