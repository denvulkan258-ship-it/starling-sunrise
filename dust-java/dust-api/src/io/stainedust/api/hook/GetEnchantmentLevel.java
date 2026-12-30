package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `GetEnchantmentLevelEvent`: the enchantments gameplay sees on `stack`, starting from its own `minecraft:enchantments`. `target` is the one enchantment a read asks for (`ItemStack.getEnchantmentLevel`), and then only its level counts; `None` when every one is read (`ItemStack.getAllEnchantments`). Set, upgrade or remove levels in `enchantments`: what is left is what fights, mining, fishing, tridents, crossbows, armor, loot and every other enchantment effect use. Tooltips, the anvil, the grindstone, the enchanting table, saves and the network keep the stack's own component. Asked on every such read, often many times a tick, on the server and on a client (its tooltip modifiers). A client without this mod keeps its vanilla tooltip; server gameplay uses the modded levels. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class GetEnchantmentLevel {
    public static final String ID = "get_enchantment_level";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:GetEnchantmentLevelEvent";

    private GetEnchantmentLevel() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
