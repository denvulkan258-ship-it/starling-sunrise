package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A saved mod list (code and content mods) was read while opening a world. Fires when a nonempty list exists, changed or unchanged, never when the lists are absent or empty (an empty saved list counts as absent), once per open. Versions use the loader's comparison; minecraft is excluded. Newly added mods are not differences. Call [`ModMismatchEvent::mark_resolved`] with a mismatched mod id to mark a migration; the first resolving listener is recorded and earlier markers cannot be removed or overwritten. When a saved mod is no longer loaded, it fires before the world opens, on the side that asks (the client in singleplayer, the dedicated server), and a resolved id is taken off the question; otherwise it fires on the opening server before world-state restoration, after preparation.
 */
public final class ModMismatch {
    public static final String ID = "mod_mismatch";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ModMismatchEvent";

    private ModMismatch() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
