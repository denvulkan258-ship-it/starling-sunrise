package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A saved mod list (code and content mods) was read while opening a world. Fires when a nonempty list exists, changed or unchanged, never when the lists are absent or empty (an empty saved list counts as absent), once per open. Versions use the loader's comparison; minecraft is excluded. Newly added mods are not differences. Call [`ModMismatchEvent::mark_resolved`] with a mismatched mod id to mark a migration; the first resolving listener is recorded and earlier markers cannot be removed or overwritten. When a saved mod is no longer loaded, it fires before the world opens, on the side that asks (the client in singleplayer, the dedicated server), and a resolved id is taken off the question; otherwise it fires on the opening server before world-state restoration, after preparation.
 */
@SideAnnotation(Side.BOTH)
public interface ModMismatch {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void modMismatch(java.lang.Object mismatches, java.util.List<java.lang.Object> resolved, CallbackInfo ci);
}