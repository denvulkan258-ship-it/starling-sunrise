package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `ItemAttributeModifierEvent`: the attribute modifiers `stack` grants (`ItemStack.getAttributeModifiers`), starting from its own `minecraft:attribute_modifiers` or its item's. Add, replace or remove entries in `modifiers`; what is left is what every reader of the stack's modifiers uses: the equipment of players, mobs, armor stands and the dragon when it changes, mobs' gear knockback and pickup choices, the attribute sync and the tooltip. A worn stack is asked again only when it changes (`ItemStack.matches`), so the answer must be the same for the same stack. Asked on the server and on a client (its tooltips). A client without this mod keeps vanilla modifiers in its tooltips; the server applies the mod's answer to attribute sync. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class ItemAttributeModifier {
    public static final String ID = "item_attribute_modifier";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemAttributeModifierEvent";

    private ItemAttributeModifier() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
