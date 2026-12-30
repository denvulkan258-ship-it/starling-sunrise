package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `SpawnClusterSizeEvent`: how many mobs one natural spawn group may contain. Runs at the group-size comparison in `NaturalSpawner.spawnCategoryForPosition` (`EventHooks.getMaxSpawnClusterSize`), after the mob was finalized, added to the level with its passengers and counted by the spawn state, so `mob` is a resident mob: `host` reads it as the level holds it, and a mod that took it out in its join listener leaves a handle that no longer resolves. `vanilla` is the species' `Mob.getMaxSpawnClusterSize`; `size` starts there. Every part of the mob's type sees `size` as the parts before it left it, in dispatch order, and writes the one signed size the group is compared with: the group stops growing once its count reaches `size`, so a size of 0 or less ends it with the mob just spawned. The host is the read-only one: a listener runs on replayed ticks and must be a pure function of its inputs.
 */
public final class SpawnClusterSize {
    public static final String ID = "spawn_cluster_size";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "EntityPart";
    public static final String EVENT = "";

    private SpawnClusterSize() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
