package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the rail `state` at `pos` may make corners (`IBaseRailBlockExtension.isFlexibleRail`). `flexible` starts true for a plain rail and false for the straight ones (powered, detector, activator); set false to keep it straight at a junction. Asked on an authoritative server as the rail and its neighbours connect (`RailState`): answer from the state and the position, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface RailFlexible {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void railFlexible(java.lang.Object dimension, java.lang.Object state, java.lang.Object pos, java.lang.Boolean flexible, CallbackInfo ci);
}