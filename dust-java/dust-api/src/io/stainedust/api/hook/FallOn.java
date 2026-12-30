package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An entity landed on a block state this part is attached to (`Block.fallOn`), after falling `event.distance` blocks. Writable `event.distance` and `event.damage_multiplier` feed the fall calculation before hurt and sounds. The multiplier starts at the block's vanilla value (normally 1.0). Damage is `floor((distance + 1e-6 - safe_fall_distance) * damage_multiplier * fall_damage_multiplier_attribute)`, with safe fall distance 3 by default. Halving distance is not halving damage. Zero multiplier or a distance within the safe fall prevents damage and generic fall sounds. An entity that cannot be hurt by the fall (creative, fall immune) is told with zero multiplier and keeps its immunity, and a cancelled fall still lands. It runs inside the entity's move, on the level random host: it reads blocks and draws the level's random in vanilla's order, and cannot write. A write the override makes (farmland turning to dirt, a turtle egg breaking) is asked with `event.request(LandingWrite::SetBlock(state))` or `LandingWrite::DestroyBlock { drop }` and lands at the block the entity landed on once the entity's batch has ticked, in the order asked, if the block is still the state it landed on. SetBlock takes an API BlockState. The complete requested batch is checked before queuing: an invalid key or ordinal refuses all writes and sibling outputs from that callback, including distance and multiplier. The original landed-state guard is checked once per batch, not between its ordered writes. Players, mobs and dropped items land here (an item as an `EntityRef` of kind `minecraft:item`, with zero multiplier: items take none); projectiles and the other entities do not.
 */
public final class FallOn {
    public static final String ID = "fall_on";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:FallOnEvent";

    private FallOn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
