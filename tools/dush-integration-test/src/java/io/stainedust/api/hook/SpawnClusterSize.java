package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `SpawnClusterSizeEvent`: how many mobs one natural spawn group may contain. Runs at the group-size comparison in `NaturalSpawner.spawnCategoryForPosition` (`EventHooks.getMaxSpawnClusterSize`), after the mob was finalized, added to the level with its passengers and counted by the spawn state, so `mob` is a resident mob: `host` reads it as the level holds it, and a mod that took it out in its join listener leaves a handle that no longer resolves. `vanilla` is the species' `Mob.getMaxSpawnClusterSize`; `size` starts there. Every part of the mob's type sees `size` as the parts before it left it, in dispatch order, and writes the one signed size the group is compared with: the group stops growing once its count reaches `size`, so a size of 0 or less ends it with the mob just spawned. The host is the read-only one: a listener runs on replayed ticks and must be a pure function of its inputs.
 */
@SideAnnotation(Side.SERVER)
public interface SpawnClusterSize {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void spawnClusterSize(java.lang.Object mob, java.lang.Integer vanilla, java.lang.Integer size, CallbackInfo ci);
}