package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the rail `state` at `pos` may climb toward a raised rail beside it (`IBaseRailBlockExtension.canMakeSlopes`). `can` starts true, as for every vanilla rail; set false to keep it flat as it connects to its neighbours (`RailState`). Asked on an authoritative server as a rail is placed or a neighbour changes it: answer from the state and the position, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface RailCanMakeSlopes {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void railCanMakeSlopes(java.lang.Object dimension, java.lang.Object state, java.lang.Object pos, java.lang.Boolean can, CallbackInfo ci);
}