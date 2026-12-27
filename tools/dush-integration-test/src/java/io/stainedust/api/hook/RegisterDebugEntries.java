package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register F3 debug entries once at client startup (NeoForge's `RegisterDebugEntriesEvent`). Each mod receives an empty batch. Push `DebugEntry::text` with its line callback or `DebugEntry::renderer` for a renderer toggle. Call [`DebugEntry::with_reduced_debug_info`] to opt an entry into showing under reduced debug info (default `false`, matching vanilla's `DebugScreenEntry.isAllowed`). Text callbacks run only while their entry is visible. Malformed or duplicate IDs (including built-in vanilla entry IDs) are logged and left out.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterDebugEntries {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerDebugEntries(java.util.List<java.lang.Object> entries, CallbackInfo ci);
}