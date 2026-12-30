package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `IItemExtension.shouldCauseBlockBreakReset`: does a break restart because the main hand changed? `stack` is the stack the break began with (vanilla's `destroyingItem`), `held` the main hand now (`None` for an empty hand). `reset` arrives with vanilla's answer: not `ItemStack.isSameItemSameComponents(held, stack)` (count left out, damage compared). `false` keeps the break and its progress going; `true` aborts it and starts it again from 0. A `true` for an unchanged stack restarts the break every tick, so it never finishes. Asked on each `continueDestroyBlock` and `startDestroyBlock` of the block the break targets, on the local player's client (single player and a server's client alike). Only the `ItemPart`s attached to `stack`'s item are asked. Client-side.
 */
public final class ShouldCauseBlockBreakReset {
    public static final String ID = "should_cause_block_break_reset";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:ShouldCauseBlockBreakResetEvent";

    private ShouldCauseBlockBreakReset() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
