package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's authoritative recipe book pair changed. `book` is a typed RecipeBookIdentity, never a custom vanilla ordinal. Rejected and unchanged custom requests do not notify. Delivery happens at the outermost commit of a transaction, once per final changed pair, so a set followed by a restore inside one transaction notifies nothing. The guest is not swapped in.
 */
public final class PlayerRecipeBookSettingsChange {
    public static final String ID = "player_recipe_book_settings_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerRecipeBookSettingsChangeEvent";

    private PlayerRecipeBookSettingsChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
