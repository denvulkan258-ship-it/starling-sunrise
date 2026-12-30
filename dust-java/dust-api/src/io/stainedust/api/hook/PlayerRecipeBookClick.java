package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player clicked a known, placeable recipe in their current recipe book. Runs after display, recipe knowledge and live menu checks, for vanilla and mod books. Runs before applying placement, including before a mod menu's `recipe_book_place` decision. `recipe` is its ID and `all` is the Shift-click form. The player is not swapped in. Server-side.
 */
public final class PlayerRecipeBookClick {
    public static final String ID = "player_recipe_book_click";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerRecipeBookClickEvent";

    private PlayerRecipeBookClick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
