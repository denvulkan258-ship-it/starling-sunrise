package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `PotionBrewEvent.Post` in `BrewingStandBlockEntity.doBrew`. `stacks` contains the renewed bottles and the as-yet unconsumed ingredient. The stand takes the edited slots before consuming the original ingredient and producing its remainder and brew sound. If Pre cancels and at least one slot matches its prior value, Post sees the replacement slots; a canceled Pre never consumes the ingredient. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PotionBrewPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void potionBrewPost(java.lang.Object pos, java.lang.Object stacks, CallbackInfo ci);
}