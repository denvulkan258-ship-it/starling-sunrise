package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `ItemAttributeModifierEvent`: the attribute modifiers `stack` grants (`ItemStack.getAttributeModifiers`), starting from its own `minecraft:attribute_modifiers` or its item's. Add, replace or remove entries in `modifiers`; what is left is what every reader of the stack's modifiers uses: the equipment of players, mobs, armor stands and the dragon when it changes, mobs' gear knockback and pickup choices, the attribute sync and the tooltip. A worn stack is asked again only when it changes (`ItemStack.matches`), so the answer must be the same for the same stack. Asked on the server and on a client (its tooltips). A client without this mod keeps vanilla modifiers in its tooltips; the server applies the mod's answer to attribute sync. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
@SideAnnotation(Side.BOTH)
public interface ItemAttributeModifier {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void itemAttributeModifier(java.lang.Object stack, java.lang.Object modifiers, CallbackInfo ci);
}