package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A slime, magma cube or sulfur cube is dying and about to split into smaller ones (NeoForge's `MobSplitEvent`, vanilla's `AbstractCubeMob.remove`): `dimension` is the level it dies in (a `PendingMobSpec` for a new child names it), `parent` its entity id (still resolvable with `host.entity(parent)`), `kind` its type, `size` its size and `child_size` the size of the children (half of it). The children vanilla made (2 to 4 for a slime or magma cube, 2 for an unprimed sulfur cube, or 0 for a primed sulfur cube above size 1) are already constructed, in order, and wait in an unbounded mutable list lent as `children` (`MobSplitChildren<'_>`, matching NeoForge's `MobSplitEvent.getChildren()`): inspect a child (`event.children.get(i)`), edit one in place (`event.children.get_mut(i)`), construct a detached [`UnspawnedMob`] (`event.children.construct(host, spec)?`) and add or swap it in (`event.children.push(child)?`, `event.children.insert(i, child)?`, `event.children.replace(i, child)?`), or remove children (`event.children.remove(i)`, `event.children.clear()`). Each child is a complete mob that has not joined the level. All original proposals have already fired `entity_constructing`; removed and canceled proposals discard their unpublished state but do not undo other Host writes. Any detached [`UnspawnedMob`] not left in the list is cleanly discarded when dropped. If a listener panics, the shared dispatcher restores its cancellation flag and disables that listener for the session. Direct writes to children and their list are not journaled, so edits made before the panic remain visible to later listeners. Set `cancel` (or return `Flow::Cancel`, or leave the list empty) to spawn no children: the construction draws stay spent and the parent still dies. If accepted, children join once each in list order. The parent's removal effects still run when it is removed, even if the split was canceled. Only for a parent above size 1, once its children are made. With no listener nothing is allocated for the list. On the server.
 */
public final class MobSplit {
    public static final String ID = "mob_split";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MobSplitEvent";

    private MobSplit() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
