package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether this menu's owner accepts a button id before `menu_button` runs. The owner chooses the ids for its own menu; there is no shared numeric range. Leave `accepted` false for ids the active menu does not support.
 */
@SideAnnotation(Side.SERVER)
public interface MenuButtonValid {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void menuButtonValid(java.lang.String menu, java.util.Optional<java.lang.String> block, java.lang.Integer id, java.lang.Boolean accepted, CallbackInfo ci);
}