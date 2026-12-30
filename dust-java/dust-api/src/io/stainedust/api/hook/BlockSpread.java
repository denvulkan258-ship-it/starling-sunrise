package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, a fluid flows or fire spreads from `from` into `to` (`kind` is `fluid` or `fire`): `FlowingFluid.spreadTo`, and `FireBlock.tick` setting fire to `to` or burning it (`checkBurnOut`). Set `canceled` to leave the block at `to` as it is. Fluids ask on every flow: answer fast.
 */
public final class BlockSpread {
    public static final String ID = "block_spread";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockSpreadEvent";

    private BlockSpread() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
