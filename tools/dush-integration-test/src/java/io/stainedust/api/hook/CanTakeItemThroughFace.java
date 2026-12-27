package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `WorldlyContainer.canTakeItemThroughFace`: whether the nonempty `stack` in `slot` of this mod block entity's container may leave through `face`. `Some(true)` or `Some(false)` replaces the declared answer, which is whether `ModContainer::outputs` lists the slot; `None` keeps it. A subscribed container refuses the take if the entity snapshot, block state or stack cannot be represented. The face's slots (`ModContainer::faces`, `getSlotsForFace`) still bound which slots are asked. This is a read-only query on the entity's position, block state, saved data and current slots, with a read-only `Host` for anything else the answer turns on (an attachment, the registries). The state is the block at this entity's own position. A hopper below pulling through `Down` (`HopperBlockEntity.canTakeItemFromContainer`) asks it, and so do `ITEMS` and `STORAGE` extracts through a side. An extract with no side does not: as NeoForge's unsided item handler, it skips the face rules. Menus use `menu_slot_rules` instead (`Slot.mayPickup`).
 */
@SideAnnotation(Side.SERVER)
public interface CanTakeItemThroughFace {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void canTakeItemThroughFace(java.lang.Object entity, java.lang.Object pos, java.lang.Object state, java.lang.Object slot, java.lang.Object stack, java.lang.Object face, java.util.Optional<java.lang.Boolean> allowed, CallbackInfo ci);
}