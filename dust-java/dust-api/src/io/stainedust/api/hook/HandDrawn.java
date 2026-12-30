package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The first-person hand is drawn (see [`HandDrawn`]), on every frame [`world_drawn`] runs, with no hand too. This is the frame's moment after the hand pass; the per-hand callback before submit, NeoForge's `RenderHandEvent`, is [`render_hand`].
 */
public final class HandDrawn {
    public static final String ID = "hand_drawn";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private HandDrawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
