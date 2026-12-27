package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge 26.3's ModifyDefaultComponentsEvent: set or remove entries in `components`, the default component map for `item`, including vanilla items. Asked once per item after registries freeze, before the owning load publishes immutable defaults. Receives a read-only DataLoadContext with the actual ServerDataLoad or ClientPreload origin, frozen registry names, settings captured once for loaded packages at this load boundary, and the shared LoadedMods view. Readers and datapack reloads do not replay this event. No runtime Host, world handles or transaction access.
 */
@SideAnnotation(Side.BOTH)
public interface ModifyDefaultComponents {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void modifyDefaultComponents(java.lang.String item, java.lang.Object components, CallbackInfo ci);
}