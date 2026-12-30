package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Asked before the client plays a block's break sound: level event 2001, which a server sends for a broken block and the client's own predicted break also plays; the server thread never asks it. Return `Flow::Cancel` when the part played its own sound through `ClientHost` (or wants none) and vanilla should stay silent. Otherwise vanilla plays the state's break sound at the block's centre, at `(volume + 1) / 2` and pitch `* 0.8`. Air is never asked. The destroy particles that follow are `add_destroy_effects`' business and are drawn either way.
 */
public final class PlayBreakSound {
    public static final String ID = "play_break_sound";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private PlayBreakSound() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
