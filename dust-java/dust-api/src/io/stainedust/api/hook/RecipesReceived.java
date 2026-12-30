package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The server's recipes of `recipe_types` arrived (NeoForge's `RecipesReceivedEvent`): `host.recipes_of_type` reads the server's recipes of those types in place of the window's own, so rebuild what you made of them. Vanilla serializers expose resolved candidates, not native ingredient predicates; matching on the server remains authoritative. The window retains the resolved recipes of the types not sent. It comes after a join, once the window has its player, and after every `/reload`, on a server whose mods asked for them (`native_datapack_sync`), single player included; with no types when the server stopped sending them and the window is back on its own recipes. A recipe's recipe book ids are not part of what arrives: `recipe_book_ids` answers them. Client-side.
 */
public final class RecipesReceived {
    public static final String ID = "recipes_received";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RecipesReceivedEvent";

    private RecipesReceived() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
