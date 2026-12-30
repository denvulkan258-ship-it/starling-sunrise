package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.callback.CallbackInfo;

public final class BlockBreak {
    public static final String ID = "block_break";
    private BlockBreak() {}

    public static CallbackInfo fire(String player, String blockId) {
        return DustApi.dispatch(ID, player, blockId);
    }
}
