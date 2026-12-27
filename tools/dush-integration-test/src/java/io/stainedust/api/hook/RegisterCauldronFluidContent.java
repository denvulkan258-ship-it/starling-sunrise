package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Say which fluid, and how much, one of your cauldron blocks holds (NeoForge `RegisterCauldronFluidContentEvent`), so the fluid capability (`FLUIDS`) fills and drains it as it does vanilla's water and lava cauldrons. Asked once the block registry is resolved, before any world opens, and again on a resource reload. Give `event.contents.register(block, fluid, total, level)` the block and fluid keys your `register` hook requested, the millibuckets the cauldron holds when full, and the name of its integer level property, or none for a cauldron only ever full. The engine refuses, with one logged warning naming both sides, a block that already has a content, a fluid that already has a cauldron, an unknown block or fluid, a level property the block lacks or that isn't an integer, and a total of 0 or one that doesn't divide evenly by the levels; the rest of a mod's contents still apply. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterCauldronFluidContent {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerCauldronFluidContent(java.lang.Object contents, CallbackInfo ci);
}