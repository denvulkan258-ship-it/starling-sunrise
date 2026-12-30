package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockEvent.EntityPlaceEvent` (and `EntityMultiPlaceEvent`, which extends it): `placer` places `state` at `pos` against `placed_against`. For `BlockItem.place` and mob placement (an enderman's carried block or a snow golem's trail), the hook fires before the block write and before an item stack shrinks; `None` is reserved for a placement with no entity. `placement` is `Single`, or `Multi` with every block the placement writes (a bed's foot and head, a door's halves, a tall plant), where `state` and `pos` stay the primary block (the foot, the lower half). For players, `placed_against` is the state adjacent to the primary placement position opposite the clicked face, including when the clicked block is replaceable. For mobs it is the state below the placement. `PlayerRef::place_block` also fires this hook before commit: `placer` is that player, `placed_against` uses the supplied face, and the level already holds the tentative states and block entities, including every cell written by `Block.setPlacedBy`. Its `Multi` lists each written cell's staged state. Cancel stops the placement: no block is committed, the stack is kept and an enderman keeps carrying its block. Server-side. Diverges from upstream: replaces the listen-only `place_block`; a mod that stopped placements by claiming `native_use_on` cancels here. A failed listener's journaled writes are discarded; a panic does not veto the placement or stop later listeners.
 */
public final class EntityPlace {
    public static final String ID = "entity_place";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private EntityPlace() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
