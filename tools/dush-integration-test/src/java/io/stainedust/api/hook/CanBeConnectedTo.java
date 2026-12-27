package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, whether the block `state` at `pos` lets the fence, wall, or iron bars or pane `connector` beside it connect to it (`IBlockExtension.canBeConnectedTo`): the block being connected to answers, not the connecting one. `kind` names the connector's vanilla rule, `direction` points from the block toward the connector and `face_solid` is whether the block's face toward it is sturdy. Asked once the connector's vanilla rule answered, each time the connector is placed or settles its shape toward the block. `Some(true)` connects, `Some(false)` refuses and `None` keeps vanilla's rule. The connector's own `connects_to` is asked after, starting from this answer, and has the last word. A panicking part is contained and vanilla's answer is used. The level is read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface CanBeConnectedTo {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void canBeConnectedTo(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object connector, java.lang.Object kind, java.lang.Object direction, java.lang.Boolean facesolid, java.util.Optional<java.lang.Boolean> answer, CallbackInfo ci);
}