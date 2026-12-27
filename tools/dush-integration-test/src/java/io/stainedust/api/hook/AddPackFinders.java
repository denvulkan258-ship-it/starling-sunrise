package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Add discoverable resource or data packs before a repository selects its packs (`AddPackFindersEvent`). The builder reports the repository's pack type. Runs at startup and whenever that repository is rediscovered; no world state is available during startup registration. Disabled native mods' listeners are skipped from the first startup discovery onwards. A callback that panics contributes no packs; later callbacks still run.
 */
@SideAnnotation(Side.BOTH)
public interface AddPackFinders {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void addPackFinders(java.lang.Object packs, CallbackInfo ci);
}