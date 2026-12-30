package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.callback.CallbackInfo;

public final class GameStart {
    public static final String ID = "game_start";
    private GameStart() {}

    public static CallbackInfo fire() {
        return DustApi.dispatch(ID);
    }
}
