package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server broadcast line is about to be logged and sent. Change `line` or set `cancel` to drop it.
 */
public final class BroadcastMessage {
    public static final String ID = "broadcast_message";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BroadcastMessageEvent";

    private BroadcastMessage() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
