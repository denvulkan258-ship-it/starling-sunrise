package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, a cauldron at `pos` is about to change fill level from `from_level` to `to_level` for `reason`. Set `cancel` to leave it unchanged. For `extinguishing` (a burning entity in a water or powder snow cauldron), the game checks after the hook returns without cancelling that the block at `pos` still has the block id and properties it judged; if not, the block is not changed.
 */
public final class CauldronLevelChanged {
    public static final String ID = "cauldron_level_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CauldronLevelChangedEvent";

    private CauldronLevelChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
