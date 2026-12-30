package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, whether `entity` may destroy the block `state` at `pos` (`IBlockExtension.canEntityDestroy`), asked where vanilla asks its per-block rule: the wither's block break (`WitherBoss.canDestroy`: not `#wither_immune`), a dangerous wither skull's blast (the entity is the skull, readable during the blast; only a block it may destroy has its resistance capped at 0.8), the dragon's `checkWalls` (a `#dragon_transparent` block is skipped before the part is asked, and a `#dragon_immune` block stays even on a yes), a zombie's door breaking (asked as the goal starts) and the turtle-egg `RemoveBlockGoal`'s target choice. `Some(true)` makes a block vanilla spares destroyable for that entity, `Some(false)` spares one it would break (the dragon is then in a wall), and `None` keeps vanilla's rule. The griefing gate (`entity_mob_griefing`) runs first, so with griefing off nothing breaks whatever the part says, and `living_destroy_block` can still keep a block the part allowed (the egg goal's target choice fires no such event). Ravager: griefing event only. A panicking part is contained and vanilla's rule is used. Asked every tick for each block in the dragon's head, neck and body: answer fast, from the inputs. The host is read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class CanEntityDestroy {
    public static final String ID = "can_entity_destroy";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private CanEntityDestroy() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
