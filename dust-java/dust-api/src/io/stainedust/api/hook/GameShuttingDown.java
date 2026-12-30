package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The game process is shutting down, after the client or dedicated server has stopped. Fires once on the process's game thread on an orderly exit, with the host for that side. NeoForge's `GameShuttingDownEvent`.
 */
public final class GameShuttingDown {
    public static final String ID = "game_shutting_down";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private GameShuttingDown() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
