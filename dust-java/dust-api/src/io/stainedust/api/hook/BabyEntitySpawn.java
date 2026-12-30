package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Two animals bred and the baby they made (if any) is about to join the world (NeoForge's `BabyEntitySpawnEvent`, vanilla's `Animal.spawnChildFromBreeding` and `Fox.FoxBreedGoal.breed`): `dimension` is the level they are in (a replacement baby's `PendingMobSpec` names it), `parent` and `partner` are entity ids, `player` and `player_entity_id` the UUID and entity id of the same player in this level who fed them into love (`getCausedByPlayer`): the initiating parent's resolved feeder first, then the partner's, or both `None`. When breeding constructed a baby (a mule for a horse and a donkey), it already has its inheritance drawn, but is not finalized or in any level: it sits in the single optional breeding slot `child` (`BabyEntitySpawnChild<'_>`). If breeding produced no initial child, the hook still fires with an empty slot that a listener may populate. Inspect the slot (`event.child.get()`), edit the child in place (`event.child.get_mut()`), construct a replacement (`event.child.construct(host, spec)?`) and swap it in (`event.child.replace(child)?`), or remove it (`event.child.take()` / `event.child.clear()`). Any detached [`UnspawnedMob`] constructed by a listener fires `entity_constructing` immediately. A detached child not left in the slot is cleanly discarded when dropped. If a listener panics, the shared dispatcher restores its cancellation flag and disables that listener for the session. Direct writes to the child and slot are not journaled, so edits made before the panic remain visible to later listeners. A replacement must be an `AgeableMob` (`minecraft:fox` for fox breeding), but need not start as a baby. This hook runs inside the breeding goal or brain behavior, before either parent's cooldown and before the initiating animal's movement and age/love tick. On acceptance, ordinary animals set the child's baby age and snap it to the initiating parent's live position with zero yaw and pitch before awarding credit. Foxes grant breeder trust and award credit using the child's pre-snap age and position, then reset the parents before setting baby age and snapping the child. Both paths insert the selected child once; its state remains unpublished through the ordinary breeding experience orb's earlier admission. Set `cancel` (or return `Flow::Cancel`) to abort breeding: matching NeoForge's `Animal.spawnChildFromBreeding` and `Fox.FoxBreedGoal.breed`, both parents are reset to age 6000 and in-love 0, breeding credit is cleared, and there is no baby, no experience, no `animals_bred` statistic, no advancement and no heart particles. By contrast, returning `Flow::Continue` with an empty slot skips spawning and finalization without resetting the parents or consuming credit. The inheritance draws the construction made stay spent. Not fired for turtles, frogs and sniffers (an egg, no baby), or their hatching; armadillos take the ordinary animal path and are included. Villagers do not post this animal-only event, matching NeoForge's documented `Animal.spawnChildFromBreeding` posting site; a rejected villager join instead leaves the child's bed free. On the server.
 */
public final class BabyEntitySpawn {
    public static final String ID = "baby_entity_spawn";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BabyEntitySpawnEvent";

    private BabyEntitySpawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
