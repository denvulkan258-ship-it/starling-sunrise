package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Additional ingredient containers for server player `player` placing or checking a recipe in the mod crafting menu `menu` (`namespace:path`) at `pos`. The player's state is not swapped in. Push block positions to `sources`; containers are used after the player's inventory, in mod order and then push order. The engine silently skips `pos`, duplicates (first wins), and unavailable or non-lendable containers. No separate container-count cap applies. Chest-like block entities and mod containers with declared slots are lendable. No answer preserves vanilla placement. The engine takes ingredients and writes changed containers back, firing `container_changed`; this hook only names sources. Asked once per recipe-book placement/apply or server transfer check, not per tick.
 */
public final class RecipeSources {
    public static final String ID = "recipe_sources";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RecipeSourcesEvent";

    private RecipeSources() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
