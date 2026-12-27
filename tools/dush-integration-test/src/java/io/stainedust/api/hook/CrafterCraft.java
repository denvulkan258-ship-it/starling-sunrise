package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A crafter at `pos` completed recipe `recipe`.
 */
@SideAnnotation(Side.SERVER)
public interface CrafterCraft {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void crafterCraft(java.lang.Object pos, java.lang.String recipe, CallbackInfo ci);
}