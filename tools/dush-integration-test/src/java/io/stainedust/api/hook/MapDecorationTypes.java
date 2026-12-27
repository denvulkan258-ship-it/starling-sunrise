package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The map decoration types a mod adds (NeoForge's `RegisterEvent` for `Registries.MAP_DECORATION_TYPE`): call `event.register(decoration)` with a `MapDecorationType` per type. Asked once at startup on every side.
 */
@SideAnnotation(Side.BOTH)
public interface MapDecorationTypes {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void mapDecorationTypes(java.util.List<java.lang.Object> types, CallbackInfo ci);
}