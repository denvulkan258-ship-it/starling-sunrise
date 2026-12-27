package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player clicked a known, placeable recipe in their current recipe book. Runs after display, recipe knowledge and live menu checks, for vanilla and mod books. Runs before applying placement, including before a mod menu's `recipe_book_place` decision. `recipe` is its ID and `all` is the Shift-click form. The player is not swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRecipeBookClick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerRecipeBookClick(java.math.BigInteger player, java.lang.String name, java.lang.String recipe, java.lang.Boolean all, CallbackInfo ci);
}