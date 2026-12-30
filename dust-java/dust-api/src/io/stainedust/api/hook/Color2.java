package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The colour resolvers block tints blend over the biomes around a block (NeoForge's `RegisterColorHandlersEvent.ColorResolvers`): `register(resolver)` adds the mod's own `BiomeColorResolver` and returns the `ColorResolver` to pass to `ClientHost::biome_tint` or `BlockAndTintGetter::block_tint`. The game blends a mod's resolver over the biome blend radius and caches it per section while it meshes, as it does vanilla's grass, foliage and water. Asked once at start on the client, before `register_block_tint_sources` and before resources load. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
public final class Color2 {
    public static final String ID = "color";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private Color2() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
