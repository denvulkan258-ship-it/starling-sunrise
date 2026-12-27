package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register factories for special item model types (NeoForge's `RegisterSpecialModelRendererEvent`). Called once at client startup, before resources load. The last registration of a type wins, including for vanilla's types. Each `minecraft:special` node is decoded and baked afresh on resource reload; the baked renderer submits to a scoped collector when the item is drawn. A listener that panics or incurs a phase refusal leaves the previous factories and replacement reports unchanged.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterSpecialModelRenderer {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerSpecialModelRenderer(java.lang.Object renderers, CallbackInfo ci);
}