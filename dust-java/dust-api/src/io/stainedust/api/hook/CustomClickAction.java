package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `CustomClickActionEvent`: a server player's client sent a `custom` click action (a dialog button or a text component's click event): its id and optional payload. Vanilla only logs it; set `cancel` to skip that. Only play-phase clicks are reported: one sent during configuration (no player yet) is not. The player is not swapped in. Server-side.
 */
public final class CustomClickAction {
    public static final String ID = "custom_click_action";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CustomClickActionEvent";

    private CustomClickAction() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
