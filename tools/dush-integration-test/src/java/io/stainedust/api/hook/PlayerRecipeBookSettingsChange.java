package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's authoritative recipe book pair changed. `book` is a typed RecipeBookIdentity, never a custom vanilla ordinal. Rejected and unchanged custom requests do not notify. Delivery happens at the outermost commit of a transaction, once per final changed pair, so a set followed by a restore inside one transaction notifies nothing. The guest is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRecipeBookSettingsChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerRecipeBookSettingsChange(java.math.BigInteger player, java.lang.String name, java.lang.Object book, java.lang.Boolean open, java.lang.Boolean filtering, CallbackInfo ci);
}