package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Supply categories and vanilla-shaped displays for custom recipe types. Asked lazily once per recipe table. Use the Host's recipe table to build `RecipeBookCategory::displays` from the type's own opaque recipe JSON. Each category names its menu, book identity and per-book search group. The display/index load boundary returns typed errors; screen integration is separate. This declaration does not register a settings book.
 */
public final class RecipeBookCategories {
    public static final String ID = "recipe_book_categories";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RecipeBookCategoriesEvent";

    private RecipeBookCategories() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
