package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Change the colours of `biome` (`minecraft:plains`) on this client: the grass, foliage (leaves, vines), dry foliage (leaf litter) and water tints, 0xRRGGBB, as its biome file and the colormaps set them. Asked for every biome when a mod calls `native_refresh_biome_colors`, which rebuilds the terrain with them; a season mod answers from its season and calls that when the season turns. The dark forest's modifier still applies to the grass set here; the swamp's noise colours replace it.
 */
@SideAnnotation(Side.CLIENT)
public interface BiomeColors {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void biomeColors(java.lang.String biome, java.lang.Object colors, CallbackInfo ci);
}