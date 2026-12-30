package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.callback.CallbackInfo;

public final class PlayerTick {
    public static final String ID = "player_tick";
    private PlayerTick() {}

    public static CallbackInfo fire(double x, double y, double z, long tick) {
        return DustApi.dispatch(ID, x, y, z, tick);
    }
}
