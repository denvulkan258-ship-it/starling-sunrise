package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player left-clicks the block `state` at `pos`, `face` the face hit (`[0, 1, 0]` is the top): where `ServerPlayerGameMode.handleBlockBreakAction` takes a dig's start, after its reach, spawn protection and world border checks, before `Block.attack` (a note block plays) or a creative break. Set `canceled` to ignore the click: the block isn't attacked, dug or broken on the server, and the player's client gets it back (its own predicted crack still shows to the clicking player). Server-side, for every player of the world (the helpers read the acting one).
 */
public final class LeftClickBlock {
    public static final String ID = "left_click_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private LeftClickBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
