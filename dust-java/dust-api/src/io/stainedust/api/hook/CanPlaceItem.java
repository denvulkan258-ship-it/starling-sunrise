package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Container.canPlaceItem`: whether `slot` of this mod block entity's container admits the offered nonempty `stack`. `Some(true)` or `Some(false)` replaces the declared `ModContainer::insert_rules` answer; `None` keeps it. A subscribed slot refuses insertion if the entity snapshot, block state or offered stack cannot be represented. Face, input-slot and stack limits still apply. This is a read-only query on the entity's position, block state, saved data and current slots, with no Host. The state is the block at this entity's own position, not the block of the hopper, dropper or other caller. Hoppers, droppers, default `ITEMS` and `STORAGE` inserts, and nonempty `/loot insert` and `/loot replace block` offers ask it. Inserts query with the remaining offer before clamping to room. Default `STORAGE.space_for` does not ask this hook: for a subscribed slot it bounds insertion by physical room after face and input checks. Menus use `menu_slot_rules` instead (`Slot.mayPlace`). Seed a filter from an accepted write, not this query. Default `ITEMS` and `STORAGE` writes to engine-managed slots emit `contents_changed` on commit (after source settlement when the commit happens during `menu_quick_move`). A provider writing its own storage can issue an explicit `set_changed` or seed the filter itself.
 */
public final class CanPlaceItem {
    public static final String ID = "can_place_item";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:CanPlaceItemEvent";

    private CanPlaceItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
