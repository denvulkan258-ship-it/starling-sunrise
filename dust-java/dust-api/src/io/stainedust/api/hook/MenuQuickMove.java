package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player shift-clicked slot `slot` of the menu of the mod block entity (`AbstractContainerMenu.quickMoveStack`, the method a Java menu overrides), on the server, before the game's own routing: move the stack where your block wants it. `subject` lends sequential access to the live resident block entity (`subject.with_view(...)`), the server `Host` (`subject.host()`), and atomic transactions (`subject.transaction(...)`); `with_view` returns `None` if the block entity was removed or replaced during the call. `slot` is the menu's index: below `container_slots` it is a container slot (the block's own, a linked slot, or a crafting result); from there on the player's inventory (27 main slots, then the hotbar). After the live slot allows pickup, `stack` copies what it holds. Take what you move out of `stack` and return `Flow::Cancel`. The same source keeps the remainder (`None` empties it) and the client gets the menu again. A result handler consumes its own inputs; the remainder stays available for the inputs it leaves until the grid changes. Left unhandled, the game undoes the listener's journaled writes before routing the same menu click without a second pickup check. A later Part sees accepted proposals. Writes through `subject.with_view(...)` validate at the boundary and apply to the live resident block entity in place. Journaled writes and the source remainder commit together; a refused move (invalid remainder, changed source or stale menu) rolls them back. Implicit container notices (`BlockEntity.setChanged`) are delivered after settlement, only to still-resident holders, and before `menu_slot_take`. Explicit `BlockEntityRef::set_changed` calls are immediate; a same-block write made by that notice's callback does not queue another notice. A panicking callback loses its journaled writes and outputs and is disabled for this hook. A later Part can still handle the move; if none does, a quick-move Part panic causes a resync instead of falling back. A panic contained in a nested hook does not by itself reject the move. For a mod container on a vanilla menu type and on a mod menu type, the left or right button, a slot that holds something and that the mod's screen shows; not for a spectator or a dead player, a menu no longer valid, nor during a drag. Asked once per click, where vanilla asks `quickMoveStack` again while it keeps moving the same item. The player's state is swapped in, so `subject.host().players().acting_player()` names them.
 */
public final class MenuQuickMove {
    public static final String ID = "menu_quick_move";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 6;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:MenuQuickMoveEvent";

    private MenuQuickMove() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
