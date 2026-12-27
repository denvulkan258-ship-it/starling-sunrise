package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's book edit or signing packet is about to be applied. `pages` is its page count; `signing` means the packet has a title. Set `cancel` to drop the edit.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerEditBook {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerEditBook(java.math.BigInteger player, java.lang.String name, java.lang.Integer pages, java.lang.Boolean signing, java.lang.Boolean cancel, CallbackInfo ci);
}