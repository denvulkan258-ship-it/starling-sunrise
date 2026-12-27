package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A brewing stand at `pos` is about to brew (`PotionBrewEvent.Pre`, in `BrewingStandBlockEntity.doBrew`): `stacks` is a copy of its five slots (three bottles, the ingredient, the fuel). Set `cancel` to skip vanilla's brew: the stand then takes `stacks` as the mods left them, uses no ingredient and plays no brew sound, and `potion_brew_post` sees those slots if at least one slot still matches its prior value. Uncanceled, changes to `stacks` are dropped. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PotionBrewPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void potionBrewPre(java.lang.Object pos, java.lang.Object stacks, java.lang.Boolean cancel, CallbackInfo ci);
}