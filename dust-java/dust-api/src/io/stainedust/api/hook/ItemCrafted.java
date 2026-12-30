package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player took a crafting grid's result (`ResultSlot.onTake`, NeoForge's `PlayerEvent.ItemCraftedEvent`): `player` is the player's uuid, `recipe` the recipe the grid matched (`minecraft:oak_planks`) and `stack` the result it took, with its components. `inputs` is the grid row by row as it was before this take used it (4 cells for an inventory's grid, 9 for a crafting table's; `None` for an empty cell): a shift-click that crafts several times is heard once per craft, each with the grid before that craft. It only hears: the take has already happened. It fires for the crafting grid of an inventory or a crafting table, on the integrated server and a dedicated server, guests included, and not for a stonecutter's, a smithing table's or a furnace's result. Server-side.
 */
public final class ItemCrafted {
    public static final String ID = "item_crafted";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemCraftedEvent";

    private ItemCrafted() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
