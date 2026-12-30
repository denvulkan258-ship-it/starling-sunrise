package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An End crystal of the End's dragon fight was destroyed, by damage or `/kill` (`EnderDragonFight.onCrystalDestroyed`), on the server, after the fight answered it. `level` is the End and `pos` the crystal's block. `respawn_crystal` is true for one of the crystals driving a respawn: the respawn was aborted, the pillars' crystals lost their protection and the exit portal is active again. Otherwise the fight counted the pillars' crystals again and its dragon, when it lives, reacted. NeoForge has no such event.
 */
public final class EndCrystalDestroyed {
    public static final String ID = "end_crystal_destroyed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private EndCrystalDestroyed() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
