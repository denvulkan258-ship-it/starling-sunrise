package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `IItemExtension.getCraftingRemainder(ItemStack)`: what `stack` leaves when consumed by crafting, furnace fuel or brewing. `remainder` arrives holding the item's data remainder. Replace it, or set it to `None` to leave nothing. A part that leaves it alone preserves the data remainder. Recipe-specific book and banner copies are handled by the recipe. Asked for each consumption on the authoritative server, with a read-only `Host`. Oversized counts, unknown items and invalid damage are refused by the stack boundary, retaining the original data remainder. API stacks cannot have count zero; use `None` to leave nothing. Native panics follow the normal Part crash path, attributed to the owning mod and Part.
 */
public final class CraftingRemainder {
    public static final String ID = "crafting_remainder";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:CraftingRemainderEvent";

    private CraftingRemainder() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
