package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player inserted a book into a lectern, after the block entity and inventory changed. `book` is the item id. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerInsertLecternBook {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerInsertLecternBook(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.String book, CallbackInfo ci);
}