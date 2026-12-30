package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, whether the block `state` at `pos` lets the fence, wall, or iron bars or pane `connector` beside it connect to it (`IBlockExtension.canBeConnectedTo`): the block being connected to answers, not the connecting one. `kind` names the connector's vanilla rule, `direction` points from the block toward the connector and `face_solid` is whether the block's face toward it is sturdy. Asked once the connector's vanilla rule answered, each time the connector is placed or settles its shape toward the block. `Some(true)` connects, `Some(false)` refuses and `None` keeps vanilla's rule. The connector's own `connects_to` is asked after, starting from this answer, and has the last word. A panicking part is contained and vanilla's answer is used. The level is read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class CanBeConnectedTo {
    public static final String ID = "can_be_connected_to";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private CanBeConnectedTo() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
