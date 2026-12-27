package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register client editor factories for world-preset keys once at startup (NeoForge's `RegisterPresetEditorsEvent`). Use [`RegisterPresetEditorsEvent::register`] to bind each preset identifier directly to its factory. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same preset replaces the earlier one (last-writer-wins), and registering a vanilla preset (`minecraft:flat`, `minecraft:single_biome_surface`) overrides its built-in editor. Unregistered presets retain their built-in editor, or their disabled Customize button.
 */
@SideAnnotation(Side.BOTH)
public interface Title {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void title(java.lang.Object self, CallbackInfo ci);
}