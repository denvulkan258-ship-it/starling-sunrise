package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A recipe is about to be unlocked for a server player. Set `cancel` to keep it locked. The player's state is not swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRecipeDiscovered {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerRecipeDiscovered(java.math.BigInteger player, java.lang.String name, java.lang.String recipe, java.lang.Boolean cancel, CallbackInfo ci);
}