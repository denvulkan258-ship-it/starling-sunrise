package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Supply categories and vanilla-shaped displays for custom recipe types. Asked lazily once per recipe table. Use the Host's recipe table to build `RecipeBookCategory::displays` from the type's own opaque recipe JSON. Each category names its menu, book identity and per-book search group. The display/index load boundary returns typed errors; screen integration is separate. This declaration does not register a settings book.
 */
@SideAnnotation(Side.BOTH)
public interface RecipeBookCategories {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void recipeBookCategories(java.util.List<java.lang.Object> categories, CallbackInfo ci);
}