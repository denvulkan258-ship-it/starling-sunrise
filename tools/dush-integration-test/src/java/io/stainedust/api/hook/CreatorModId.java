package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IItemExtension.getCreatorModId`: the mod that made `stack`, which a recipe viewer or tooltip names, instead of the mod that registered its item. `mod_id` arrives as the item id's namespace; set it to another mod (a universal bucket holding that mod's fluid, a facade of its block) or `None` for no mod. Asked by `ItemResource::creator_mod_id`, from client tooltips and viewers as well as the server: answer from the stack alone. Only the `ItemPart`s attached to `stack`'s item are asked: an item with none costs one table lookup.
 */
@SideAnnotation(Side.BOTH)
public interface CreatorModId {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void creatorModId(java.lang.Object stack, java.util.Optional<java.lang.String> modid, CallbackInfo ci);
}