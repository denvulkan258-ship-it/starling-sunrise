package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The End's dragon respawn reached `stage` (`EnderDragonFight.setRespawnStage`, and `respawnDragon`'s start), on the server. `level` is the End. Heard once per stage: [`DragonRespawnStage::Start`] when the crystals on the exit portal start it, each later stage as the sequence moves on, and [`DragonRespawnStage::End`] once the new dragon flies. A respawn aborted by a destroyed portal crystal reaches no stage (`end_crystal_destroyed` hears it). NeoForge has no such event.
 */
public final class DragonRespawnStage {
    public static final String ID = "dragon_respawn_stage";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private DragonRespawnStage() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
