package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a new server level selects its initial world spawn (NeoForge's `LevelEvent.CreateSpawnPosition`), after the Overworld's `level_load` and before the remaining configured levels are opened. The vanilla Debug preset uses its fixed spawn and skips this hook.
 */
@SideAnnotation(Side.SERVER)
public interface CreateSpawnPosition {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void createSpawnPosition(java.lang.Object position, java.lang.Object rotation, java.lang.Boolean cancel, CallbackInfo ci);
}