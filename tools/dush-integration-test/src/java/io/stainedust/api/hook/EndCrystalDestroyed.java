package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An End crystal of the End's dragon fight was destroyed, by damage or `/kill` (`EnderDragonFight.onCrystalDestroyed`), on the server, after the fight answered it. `level` is the End and `pos` the crystal's block. `respawn_crystal` is true for one of the crystals driving a respawn: the respawn was aborted, the pillars' crystals lost their protection and the exit portal is active again. Otherwise the fight counted the pillars' crystals again and its dragon, when it lives, reacted. NeoForge has no such event.
 */
@SideAnnotation(Side.SERVER)
public interface EndCrystalDestroyed {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void endCrystalDestroyed(java.lang.Object level, java.lang.Object pos, java.lang.Boolean respawncrystal, CallbackInfo ci);
}