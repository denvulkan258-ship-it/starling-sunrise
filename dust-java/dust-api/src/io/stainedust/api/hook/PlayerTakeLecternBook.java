package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player took the book from a lectern, after the menu and block entity changed. `book` is the removed item id. Server-side.
 */
public final class PlayerTakeLecternBook {
    public static final String ID = "player_take_lectern_book";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerTakeLecternBookEvent";

    private PlayerTakeLecternBook() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
