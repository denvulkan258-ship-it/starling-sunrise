package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `FinalizeSpawnEvent`: the unspawned mob of type `kind` is at `pos`. Where vanilla calls `Mob.finalizeSpawn` (equipment, attributes, variants and class setup), this event precedes it. Monster spawner blocks, spawner minecarts and trial spawners also post this event for configured NBT; they lend the loaded mob and still skip vanilla finalization for those attempts. `spawner` is `Spawner::Block` for a monster spawner block (`SpawnerBlockEntity`), `Spawner::Trial` for a trial spawner block (`TrialSpawnerBlockEntity`), `Spawner::Minecart` for a spawner minecart (`MinecartSpawner`), or `None` otherwise (`FinalizeSpawnEvent.getSpawner`). A minecart handle reads the current cart state through the supplied read-only host. `difficulty` is the local difficulty finalization reads: change it to change what the mob gets. There are two cancels. Return `Flow::Cancel` to skip finalization: no finalizeSpawn runs, and the mob still spawns, without vanilla finalization (configured data and the spawner’s separate equipment table are not finalization). Set `spawn_cancelled` to stop the spawn: no mob is added; on spawners, vanilla finalization (when unconfigured and not skipped with `Flow::Cancel`), trial persistence and any configured equipment table roll still run before `spawn_cancelled` vetoes admission (matching NeoForge's `EventHooks.finalizeMobSpawnSpawner`, `BaseSpawner.serverTick`, `TrialSpawner.spawnMob` and `NeoForgeEventHandler.builtinMobSpawnBlocker`), while outside spawners finalization does not run. It draws nothing itself; skipped finalization skips its draws, and with no listener or an untouched event the draws are vanilla's. Outside spawners, fired only where vanilla 26.3 calls `finalizeSpawn` on a mob the game makes, with vanilla's `reason` at that call: natural spawning, chunk generation's animals, spawners, trial spawners, patrols, raids and sieges, zombie reinforcements, a cat spawner's cat, phantoms, jockeys, `/summon` and `/raid`, spawn eggs and dispensers, the nether portal's piglin (`Structure`), a skeleton trap's horse and riders, an evoker's vexes and wandering traders. A conversion fires with `Conversion`, and a cancel there leaves the converted mob as it is. Not fired where vanilla creates the mob without `finalizeSpawn`: breeding and a baby from a spawn egg, an infested block's or effect's silverfish, a thrown egg's chick, a thrown pearl's endermite, a hatching egg's turtle, sniffer or tadpole, a copper golem built from blocks, a slime from the oozing effect and a lightning trap's horse. Nor for entities loaded from disk or structure mobs placed by world generation. `mob` is a scoped [`UnspawnedMobEditor`] borrowing the mob itself, not yet in a level: read it directly (`event.mob.kind()`, `event.mob.equipment(slot)`, `event.mob.attribute_base(id)`) and change it directly (`event.mob.set_equipment(slot, item)`, `event.mob.set_attribute_base(id, base)`, tags and the custom name) without passing `host`. The loan lasts only for this hook call; the ender dragon (kept apart from mobs) answers its `kind` and `position` and `Unsupported` for the rest. Listeners run before finalization: finalization's own rolls (equipment, attribute bonuses, variants) still run after them and overwrite what a listener put in the same slot or attribute; `Flow::Cancel` keeps every edit, since no finalization follows. A mob finalization itself makes (a chicken jockey's chicken, a zombie horse's rider) gets its own stack loan. `group` is the pack's spawn group data (`SpawnGroupData`, `SpawnGroup`): what the listener leaves there is what finalization reads for this mob. Chunk generation threads it through the pack; live spawning does not yet thread group data through its packs. The host is the read-only one, and `event.mob` changes nothing but this mob: listeners run on replayed ticks, so they must be pure functions of their inputs and edit only `mob` and `group`. Server-side.
 */
public final class FinalizeSpawn {
    public static final String ID = "finalize_spawn";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FinalizeSpawnEvent";

    private FinalizeSpawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
