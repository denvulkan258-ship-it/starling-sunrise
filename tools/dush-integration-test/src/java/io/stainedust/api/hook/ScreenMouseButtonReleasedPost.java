package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mouse release after the receiving screen handled or declined it (`ScreenEvent.MouseButtonReleased.Post`). The matching Pre must not have cancelled. `screen`, `button` and `modifiers` come from the release's Pre, not the earlier press or a screen the release opened. Every listener sees `was_release_handled`, the original answer from the receiving handler. Completing quick-craft is not itself a handled release: the child still answers. An early swallowed container release is handled. Listeners share `result`: `TriState::Default` keeps that answer, `TriState::True` forces handled and `TriState::False` forces unhandled. An unhandled release can reach gameplay mappings if no screen remains open.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenMouseButtonReleasedPost {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void screenMouseButtonReleasedPost(java.lang.Object screen, java.lang.Integer button, java.lang.Integer modifiers, java.lang.Boolean wasreleasehandled, java.lang.Object result, CallbackInfo ci);
}