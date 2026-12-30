package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Not `loot_drops`: that is the loot-modifier step, which edits the stacks a table rolled (blocks, shearing, a mob's table). This hook fires once after it, on the entity's whole collected drop list, and nothing is spawned until it returns. A dying mob, server player or armor stand `entity` of `kind` (`player` is a player's UUID) is about to drop `drops`, the items `LivingEntity.dropAllDeathLoot` collected (NeoForge's `LivingDropsEvent`): the loot tables' stacks (after `loot_drops`), the equipment that rolled to drop, a mob's own extras (an enderman's carried block, a fox's mouth item, a piglin's inventory, a copper golem's preserved equipment) and a player's inventory, each with the position, motion and pickup delay its item entity will have. Edit the list (take out, change or add drops) or set `cancel` for no drops at all; empty stacks don't drop. `source` is the killing blow (`causing` and `direct` entity ids, 0 when none or not known); a player who dies with no recorded blow gets the source `living_death` heard (`generic_kill` for `/kill`). `recently_hit` is whether a player hurt it within 100 ticks, which is what lets a mob drop its equipment. An armor stand fires it from `brokenByAnything` with an empty list (its stand item and its equipment pop outside the list, as in vanilla). Experience orbs are not in the list (`living_experience_drop`, heard just before this hook, as in NeoForge; the orbs join the level after the items); a spectator, who drops nothing, doesn't call this. Each `ItemDrop` also sets the item entity's `thrower`, `target` (the only player who may pick it up), `no_gravity` and starting `age` (`ItemDrop::UNLIMITED_LIFETIME` never despawns); a drop left as it was spawns as before. Server-side.
 */
public final class LivingDrops {
    public static final String ID = "living_drops";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingDropsEvent";

    private LivingDrops() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
