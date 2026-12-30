package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The server answered a recipe click in a mod menu's recipe book with missing items, and the client is about to draw the recipe's ghosts: the place vanilla calls the component's `fillGhostRecipe(ghostSlots, display, context)`. `display` is the alternative the player clicked, sent directly by the server for the current opening. `ghosts` arrives holding the game's own ghosts for the menu's layout (a crafting, furnace, stonecutter or smithing layout maps the display to its slots; a `Mod` layout arrives empty); add, change or clear them. Following vanilla's `GhostSlots.setSlot`, each ghost's `display` resolves to stacks as the book's own displays do against the screen's actual shown slots: a nonempty resolved display replaces any prior ghost for the same physical slot in place (preserving slot order), while an unresolved empty display is dropped without erasing a prior ghost, and a slot the menu's screen hides or lacks is omitted. There is no separate ghost-count cap beyond the screen's actual shown slots. A listener that pushes nothing leaves what arrived. Asked for the open menu's book only, once per server ghost response, by the part of the menu's type; a menu with none skips the hook. Client-side, with the `ClientHost`.
 */
public final class RecipeBookGhost {
    public static final String ID = "recipe_book_ghost";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "MenuPart";
    public static final String EVENT = "event:RecipeBookGhostEvent";

    private RecipeBookGhost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
