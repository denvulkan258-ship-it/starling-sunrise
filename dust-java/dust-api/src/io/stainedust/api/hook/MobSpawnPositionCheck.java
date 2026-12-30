package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `MobSpawnEvent.PositionCheck`: may this mob stand at `pos` in `level`? `Default` runs its own spawn rules and obstruction check. `Succeed` and `Fail` answer instead, skipping those checks. An ordinary spawner with custom rules checks only obstruction on `Default`. Natural mobs, chunk-generation packs and `BaseSpawner` ticks (monster spawner blocks and spawner minecarts) fire this hook; trial spawners check obstruction directly. `spawner` is `Spawner::Block` for a monster spawner block, `Spawner::Minecart` for a spawner minecart, and `None` otherwise. `mob` is a scoped read-only [`UnspawnedMobView`] of the actual new or loaded candidate. A refusal drops it. Otherwise the same body goes to finalization and admission. Creating it does not draw from the level's random. Server-side.
 */
public final class MobSpawnPositionCheck {
    public static final String ID = "mob_spawn_position_check";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MobSpawnPositionCheckEvent";

    private MobSpawnPositionCheck() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
