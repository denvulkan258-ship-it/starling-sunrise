package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `WorldlyContainer.canTakeItemThroughFace`: whether the nonempty `stack` in `slot` of this mod block entity's container may leave through `face`. `Some(true)` or `Some(false)` replaces the declared answer, which is whether `ModContainer::outputs` lists the slot; `None` keeps it. A subscribed container refuses the take if the entity snapshot, block state or stack cannot be represented. The face's slots (`ModContainer::faces`, `getSlotsForFace`) still bound which slots are asked. This is a read-only query on the entity's position, block state, saved data and current slots, with a read-only `Host` for anything else the answer turns on (an attachment, the registries). The state is the block at this entity's own position. A hopper below pulling through `Down` (`HopperBlockEntity.canTakeItemFromContainer`) asks it, and so do `ITEMS` and `STORAGE` extracts through a side. An extract with no side does not: as NeoForge's unsided item handler, it skips the face rules. Menus use `menu_slot_rules` instead (`Slot.mayPickup`).
 */
public final class CanTakeItemThroughFace {
    public static final String ID = "can_take_item_through_face";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:CanTakeItemThroughFaceEvent";

    private CanTakeItemThroughFace() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
