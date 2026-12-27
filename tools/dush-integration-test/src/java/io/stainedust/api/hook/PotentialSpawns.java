package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Possible natural spawns at a server position (NeoForge's `LevelEvent.PotentialSpawns`, `NaturalSpawner.mobsAt`). Mods may add or remove entries, or cancel to make the list empty. Mods can read the world, but cannot write it during the spawn pass.
 */
@SideAnnotation(Side.SERVER)
public interface PotentialSpawns {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void potentialSpawns(java.lang.String dimension, java.lang.String category, java.lang.Object pos, java.util.List<java.lang.Object> entries, java.lang.Boolean canceled, CallbackInfo ci);
}