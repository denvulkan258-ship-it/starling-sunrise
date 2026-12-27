package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The End's dragon respawn reached `stage` (`EnderDragonFight.setRespawnStage`, and `respawnDragon`'s start), on the server. `level` is the End. Heard once per stage: [`DragonRespawnStage::Start`] when the crystals on the exit portal start it, each later stage as the sequence moves on, and [`DragonRespawnStage::End`] once the new dragon flies. A respawn aborted by a destroyed portal crystal reaches no stage (`end_crystal_destroyed` hears it). NeoForge has no such event.
 */
@SideAnnotation(Side.SERVER)
public interface DragonRespawnStage {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void dragonRespawnStage(java.lang.Object level, java.lang.Object stage, CallbackInfo ci);
}