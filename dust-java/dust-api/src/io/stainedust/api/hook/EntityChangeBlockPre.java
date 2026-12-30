package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An entity changes the block at `pos` from `from` to `to`, before its neighbour updates. `player` is the player whose landing changed it; `entity` and `kind` identify a mob for a mob's block-changing action. Cancel to keep `from`. Farmland landings use `farmland_trample` instead; `entity_change_block` observes a completed mob block change.
 */
public final class EntityChangeBlockPre {
    public static final String ID = "entity_change_block_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EntityChangeBlockPreEvent";

    private EntityChangeBlockPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
