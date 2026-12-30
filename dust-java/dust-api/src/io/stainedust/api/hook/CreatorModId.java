package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IItemExtension.getCreatorModId`: the mod that made `stack`, which a recipe viewer or tooltip names, instead of the mod that registered its item. `mod_id` arrives as the item id's namespace; set it to another mod (a universal bucket holding that mod's fluid, a facade of its block) or `None` for no mod. Asked by `ItemResource::creator_mod_id`, from client tooltips and viewers as well as the server: answer from the stack alone. Only the `ItemPart`s attached to `stack`'s item are asked: an item with none costs one table lookup.
 */
public final class CreatorModId {
    public static final String ID = "creator_mod_id";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:CreatorModIdEvent";

    private CreatorModId() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
