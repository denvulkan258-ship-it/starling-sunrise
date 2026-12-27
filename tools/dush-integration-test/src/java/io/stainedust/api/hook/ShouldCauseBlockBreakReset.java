package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `IItemExtension.shouldCauseBlockBreakReset`: does a break restart because the main hand changed? `stack` is the stack the break began with (vanilla's `destroyingItem`), `held` the main hand now (`None` for an empty hand). `reset` arrives with vanilla's answer: not `ItemStack.isSameItemSameComponents(held, stack)` (count left out, damage compared). `false` keeps the break and its progress going; `true` aborts it and starts it again from 0. A `true` for an unchanged stack restarts the break every tick, so it never finishes. Asked on each `continueDestroyBlock` and `startDestroyBlock` of the block the break targets, on the local player's client (single player and a server's client alike). Only the `ItemPart`s attached to `stack`'s item are asked. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ShouldCauseBlockBreakReset {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void shouldCauseBlockBreakReset(java.lang.Object stack, java.util.Optional<java.lang.Object> held, java.lang.Boolean reset, CallbackInfo ci);
}