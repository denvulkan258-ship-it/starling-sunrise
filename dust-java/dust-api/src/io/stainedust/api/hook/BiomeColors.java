package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Change the colours of `biome` (`minecraft:plains`) on this client: the grass, foliage (leaves, vines), dry foliage (leaf litter) and water tints, 0xRRGGBB, as its biome file and the colormaps set them. Asked for every biome when a mod calls `native_refresh_biome_colors`, which rebuilds the terrain with them; a season mod answers from its season and calls that when the season turns. The dark forest's modifier still applies to the grass set here; the swamp's noise colours replace it.
 */
public final class BiomeColors {
    public static final String ID = "biome_colors";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BiomeColorsEvent";

    private BiomeColors() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
