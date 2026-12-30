package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerInteractEvent.RightClickItem`, immediately before `Item.use`. Cancel skips its Part and vanilla behaviour; its result defaults to `Pass`. `Success`, `SuccessServer` and `Consume` end the client's hand loop. `Success` swings on the client, `SuccessServer` on the server, and `Consume` has no swing. A client without this mod predicts vanilla here; the server corrects it.
 */
public final class RightClickItem {
    public static final String ID = "right_click_item";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RightClickItemEvent";

    private RightClickItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
