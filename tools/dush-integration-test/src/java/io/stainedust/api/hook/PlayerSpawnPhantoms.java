package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerSpawnPhantomsEvent`: the phantom spawner is about to decide whether to try a spawn near a non-spectator server player, before its difficulty and rest rolls. `result` starts empty, meaning `Default` (skylight and sea level check); `Allow` skips that check and `Deny` stops the attempt. `phantoms` starts with a randomly drawn group size; set it to override the count. Without mods the original draw order is kept.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSpawnPhantoms {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void playerSpawnPhantoms(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.util.Optional<java.lang.Object> result, java.util.Optional<java.lang.Integer> phantoms, CallbackInfo ci);
}