package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `GetEnchantmentLevelEvent`: the enchantments gameplay sees on `stack`, starting from its own `minecraft:enchantments`. `target` is the one enchantment a read asks for (`ItemStack.getEnchantmentLevel`), and then only its level counts; `None` when every one is read (`ItemStack.getAllEnchantments`). Set, upgrade or remove levels in `enchantments`: what is left is what fights, mining, fishing, tridents, crossbows, armor, loot and every other enchantment effect use. Tooltips, the anvil, the grindstone, the enchanting table, saves and the network keep the stack's own component. Asked on every such read, often many times a tick, on the server and on a client (its tooltip modifiers). A client without this mod keeps its vanilla tooltip; server gameplay uses the modded levels. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
@SideAnnotation(Side.BOTH)
public interface GetEnchantmentLevel {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void getEnchantmentLevel(java.lang.Object stack, java.util.Optional<java.lang.Object> target, java.lang.Object enchantments, CallbackInfo ci);
}