package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a screen's preedit handler (`ScreenEvent.Preedit.Pre`, vanilla's `GuiEventListener.preeditUpdated`): the input method is composing `full_text` (empty when the composition ended), with the caret at byte `caret_position`, split into `blocks` of which `focused_block` is the one being converted. Set `canceled` and no text field sees it, and `screen_preedit_post` does not fire. Fires on the window while a screen is open, even when no text field is focused.
 */
public final class ScreenPreeditPre {
    public static final String ID = "screen_preedit_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenPreeditPreEvent";

    private ScreenPreeditPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
