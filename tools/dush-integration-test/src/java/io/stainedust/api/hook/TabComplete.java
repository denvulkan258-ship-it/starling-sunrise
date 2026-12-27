package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest asked to complete `command`; owned API `Suggestion` records may be added to or filtered from `suggestions`. `range` is the replaced byte range. The game snapshots completions only when a listener subscribes.
 */
@SideAnnotation(Side.SERVER)
public interface TabComplete {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void tabComplete(java.math.BigInteger player, java.lang.String name, java.lang.String command, java.lang.Object range, java.util.List<java.lang.Object> suggestions, CallbackInfo ci);
}