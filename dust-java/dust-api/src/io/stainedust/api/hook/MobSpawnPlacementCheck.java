package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `MobSpawnEvent.SpawnPlacementCheck`: may the entity type `kind` spawn at `pos` in `level` for `reason`? This server hook runs after `SpawnPlacements.checkSpawnRules` evaluates the type's spawn predicate. `default_result` is the effective predicate result, including predicates composed or replaced through `Registrar::register_spawn_placement`. It can differ from vanilla even for a vanilla entity type. `result` starts as `Default`, which keeps that answer. Set `Succeed` or `Fail` to override it for this check. The predicates have already drawn from `event.random`, the caller's stream (NeoForge's `SpawnPlacementCheck.getRandom()`). Each listener borrows that same stream; replacing its local reference cannot redirect later listeners. Draws advance the stream even if the result stays `Default` or the spawn is later refused. It runs at `SpawnPlacements.checkSpawnRules`: natural spawning, chunk-generation packs, zombie reinforcements, spawners and trial spawners, and a mod's `LevelRef::check_spawn_rules`. That query calls the hook after each light attempt's predicate, unless it refuses the type in Peaceful before either callback. The query's predicate sees the overridden sky and block light, including sky light used for sky visibility, so `default_result` reflects that view. The hook's `level` still reads the real level. All attempts share one copy of the level random, never written back. A listener asking `check_spawn_rules` during that query or while the engine holds the level random out of the level gets `Unavailable`. Spawners check the resolved entity type before creation, including non-mobs. Patrols and village sieges call their vanilla predicates directly, bypassing both registration and this hook. Ordinary spawners with custom spawn rules skip it; trial spawners check their custom rules afterward. `/summon` and spawn eggs do not check placements. `level` (also named by `dimension`) is the level the entity would spawn in. Like NeoForge's `SpawnPlacementCheck`, this hook carries no spawner identity — inspect `reason` instead. The hook lends a read-only host. Listeners should be pure functions of their inputs because the checks run again on replayed ticks. Beyond NeoForge: one `SpawnCheck` answers this hook and `mob_spawn_position_check`; NeoForge gives them separate enums with the same three constants.
 */
public final class MobSpawnPlacementCheck {
    public static final String ID = "mob_spawn_placement_check";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MobSpawnPlacementCheckEvent";

    private MobSpawnPlacementCheck() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
