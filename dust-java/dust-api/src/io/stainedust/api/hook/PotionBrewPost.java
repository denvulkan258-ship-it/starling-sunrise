package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `PotionBrewEvent.Post` in `BrewingStandBlockEntity.doBrew`. `stacks` contains the renewed bottles and the as-yet unconsumed ingredient. The stand takes the edited slots before consuming the original ingredient and producing its remainder and brew sound. If Pre cancels and at least one slot matches its prior value, Post sees the replacement slots; a canceled Pre never consumes the ingredient. Server-side.
 */
public final class PotionBrewPost {
    public static final String ID = "potion_brew_post";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PotionBrewPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
