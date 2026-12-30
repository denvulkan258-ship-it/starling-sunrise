package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player inserted a book into a lectern, after the block entity and inventory changed. `book` is the item id. Server-side.
 */
public final class PlayerInsertLecternBook {
    public static final String ID = "player_insert_lectern_book";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerInsertLecternBookEvent";

    private PlayerInsertLecternBook() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
