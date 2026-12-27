package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mouse press after the receiving screen handled or declined it (`ScreenEvent.MouseButtonPressed.Post`). The matching Pre must not have cancelled. `screen`, `button`, `modifiers` and `double_click` are the press Pre values, even if the press closed or replaced that screen. Every listener sees `was_click_handled`, the receiving handler's original answer. A hit on the first child counts as handled even when that child declines and does not take focus. Listeners share `result`: `TriState::Default` keeps that answer, `TriState::True` forces handled and `TriState::False` forces unhandled. The final answer controls double-click history and whether the press can reach gameplay mappings if no screen remains open.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseButtonPressedPost {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void screenMouseButtonPressedPost(java.lang.Object screen, java.lang.Integer button, java.lang.Integer modifiers, java.lang.Boolean doubleclick, java.lang.Boolean wasclickhandled, java.lang.Object result, CallbackInfo ci);
}