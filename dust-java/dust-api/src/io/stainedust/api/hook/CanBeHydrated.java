package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether `fluid` at `fluid_pos` waters the farmland this part is attached to, the block `state` at `pos` (`IBlockExtension.canBeHydrated`): set `hydrates` to `Some(true)` or `Some(false)`, or leave it `None` for vanilla's rule, a fluid in `#minecraft:water`. `FarmlandBlock.randomTick` scans the 9×2×9 box from `pos` (x and z from −4 to 4, y 0 and 1) and asks only where the fluid is not empty, in x, then y, then z order; the first position that hydrates ends the scan, and the farmland goes to moisture 7. A session water ticket waters the farmland without scanning. Asked on an authoritative server; the level is read-only. With no Part attached to the farmland, the scan is vanilla's. If the content owner subscribed and is switched off, only earlier enabled Parts can answer. An enabled mod's session water ticket or a fluid accepted by an earlier Part can still wet the block. Otherwise the random tick keeps its state: water-tag fallback, rain and dry-out are held. This does not prevent trampling. Diverges from upstream: new hook.
 */
public final class CanBeHydrated {
    public static final String ID = "can_be_hydrated";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private CanBeHydrated() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
