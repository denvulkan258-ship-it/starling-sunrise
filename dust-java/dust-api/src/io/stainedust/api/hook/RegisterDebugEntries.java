package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register F3 debug entries once at client startup (NeoForge's `RegisterDebugEntriesEvent`). Each mod receives an empty batch. Push `DebugEntry::text` with its line callback or `DebugEntry::renderer` for a renderer toggle. Call [`DebugEntry::with_reduced_debug_info`] to opt an entry into showing under reduced debug info (default `false`, matching vanilla's `DebugScreenEntry.isAllowed`). Text callbacks run only while their entry is visible. Malformed or duplicate IDs (including built-in vanilla entry IDs) are logged and left out.
 */
public final class RegisterDebugEntries {
    public static final String ID = "register_debug_entries";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterDebugEntriesEvent";

    private RegisterDebugEntries() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
