package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register client editor factories for world-preset keys once at startup (NeoForge's `RegisterPresetEditorsEvent`). Use [`RegisterPresetEditorsEvent::register`] to bind each preset identifier directly to its factory. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same preset replaces the earlier one (last-writer-wins), and registering a vanilla preset (`minecraft:flat`, `minecraft:single_biome_surface`) overrides its built-in editor. Unregistered presets retain their built-in editor, or their disabled Customize button.
 */
public final class Title {
    public static final String ID = "title";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private Title() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
