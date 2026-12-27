package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The server's difficulty changed, from `from` to `to` (`peaceful`, `easy`, `normal`, `hard`; NeoForge's `DifficultyChangeEvent`). It is vanilla's `MinecraftServer.setDifficulty`, which `/difficulty`, a dedicated server's management and a test environment's difficulty all go through, and it is told only when the difficulty is another one. It only hears: the change has already happened. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface DifficultyChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void difficultyChanged(java.lang.String from, java.lang.String to, CallbackInfo ci);
}