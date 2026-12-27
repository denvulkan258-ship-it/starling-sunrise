package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `MobSpawnEvent.PositionCheck`: may this mob stand at `pos` in `level`? `Default` runs its own spawn rules and obstruction check. `Succeed` and `Fail` answer instead, skipping those checks. An ordinary spawner with custom rules checks only obstruction on `Default`. Natural mobs, chunk-generation packs and `BaseSpawner` ticks (monster spawner blocks and spawner minecarts) fire this hook; trial spawners check obstruction directly. `spawner` is `Spawner::Block` for a monster spawner block, `Spawner::Minecart` for a spawner minecart, and `None` otherwise. `mob` is a scoped read-only [`UnspawnedMobView`] of the actual new or loaded candidate. A refusal drops it. Otherwise the same body goes to finalization and admission. Creating it does not draw from the level's random. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MobSpawnPositionCheck {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void mobSpawnPositionCheck(java.lang.String dimension, java.lang.String kind, java.lang.Object reason, java.lang.Object pos, java.lang.Object level, java.util.Optional<java.lang.Object> spawner, java.lang.Object mob, java.lang.Object result, CallbackInfo ci);
}