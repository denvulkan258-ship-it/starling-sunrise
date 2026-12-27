package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player selected a stonecutter recipe, after the menu accepted its button. `recipe` is the zero-based button index. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerStonecutterRecipeSelect {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerStonecutterRecipeSelect(java.math.BigInteger player, java.lang.String name, java.lang.Integer recipe, CallbackInfo ci);
}