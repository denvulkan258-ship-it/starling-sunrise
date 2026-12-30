package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Claim at client registration that this enabled mod provides render controls, by pushing `()` onto `event.providers`. Saved non-vanilla render overrides (`sunrise-graphics.txt` and extended render distance) apply only when at least one enabled mod answers this hook, before the worker pool and renderer are created; otherwise engine defaults apply. Answering the hook is the claim.
 */
public final class RegisterRenderControls {
    public static final String ID = "register_render_controls";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterRenderControlsEvent";

    private RegisterRenderControls() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
