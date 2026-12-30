package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A recipe viewer's "+" on a mod menu (JEI's `IRecipeTransferHandler`): move one set of `recipe`'s ingredients (as many as the items allow with `max`) from `player`'s inventory into the open menu of a mod menu type, or with `dry_run` only say what that would do. Asked on the server before the game's own grid transfer, only for a mod menu type whose part answers, with `menu` its type, `pos` its block (None for a menu with no block) and `recipe` the recipe's id as the viewer sent it. Return `Some(Moves)` once moved, or `Missing`, `NoRoom` or `NotIntoMenu`; a part that returns None lets the game try its own crafting-grid transfer. A dry run must move nothing. With `dry_run` a part may also push the recipe's cells nothing fills to `missing_cells`, and the cells it lacks but could craft to `craftable_cells` (both empty by default), in `RecipeTransferCheck`'s cell order; the game keeps the ones below the recipe's cell count (its known layout: one for stonecutting, 256 for a recipe it can't inspect), each once, in ascending order, and ignores both outside a dry run.
 */
public final class MenuTransfer {
    public static final String ID = "menu_transfer";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:MenuTransferEvent";

    private MenuTransfer() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
