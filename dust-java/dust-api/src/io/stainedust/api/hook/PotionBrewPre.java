package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A brewing stand at `pos` is about to brew (`PotionBrewEvent.Pre`, in `BrewingStandBlockEntity.doBrew`): `stacks` is a copy of its five slots (three bottles, the ingredient, the fuel). Set `cancel` to skip vanilla's brew: the stand then takes `stacks` as the mods left them, uses no ingredient and plays no brew sound, and `potion_brew_post` sees those slots if at least one slot still matches its prior value. Uncanceled, changes to `stacks` are dropped. Server-side.
 */
public final class PotionBrewPre {
    public static final String ID = "potion_brew_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PotionBrewPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
