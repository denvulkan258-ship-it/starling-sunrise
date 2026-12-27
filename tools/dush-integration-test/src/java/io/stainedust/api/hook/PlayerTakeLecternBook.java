package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player took the book from a lectern, after the menu and block entity changed. `book` is the removed item id. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerTakeLecternBook {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerTakeLecternBook(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.String book, CallbackInfo ci);
}