package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `IItemExtension.canFitInsideContainerItems`: may `stack` go inside an item that holds items? `fits` arrives with vanilla's answer (`Item.canFitInsideContainerItems`): every stack fits except a shulker box. Set it `true` or `false`. It is asked, on both sides, wherever that rule is: - a shulker box's slots (`ShulkerBoxSlot.mayPlace`), in its menu and a guest's; - a bundle (`BundleContents.canItemBeInBundle`): a click that puts the stack in a bundle, and the `/item` bundle contents; - the item slots a mod gives an item (`item_container`) and its bundle slots. A hopper filling a shulker box doesn't ask: vanilla tests the block there, not this. A `true` for a shulker box lets shulker boxes nest. That is the mod's choice, and the NBT readers' depth limit still bounds it. Only the `ItemPart`s attached to `stack`'s item are asked. It is given the loop `context` of the side that runs the menu or the insert and takes no `Host`, so answer from the stack and `context` alone, and fast: a click may ask it for each slot it checks. With no part on the stack's item the cost is one table lookup, and the stack isn't converted. The contract beyond the method's name and parameters is Sunrise's reading, not checked against NeoForge's. Diverges from upstream: new hook. A client without this mod predicts vanilla here; the server corrects it. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class CanFitInsideContainerItems {
    public static final String ID = "can_fit_inside_container_items";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:CanFitInsideContainerItemsEvent";

    private CanFitInsideContainerItems() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
