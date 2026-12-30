package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Add discoverable resource or data packs before a repository selects its packs (`AddPackFindersEvent`). The builder reports the repository's pack type. Runs at startup and whenever that repository is rediscovered; no world state is available during startup registration. Disabled native mods' listeners are skipped from the first startup discovery onwards. A callback that panics contributes no packs; later callbacks still run.
 */
public final class AddPackFinders {
    public static final String ID = "add_pack_finders";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AddPackFindersEvent";

    private AddPackFinders() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
