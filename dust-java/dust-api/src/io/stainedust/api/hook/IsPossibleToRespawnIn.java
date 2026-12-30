package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether a player can respawn inside `state` at a forced spawn point (`Block.isPossibleToRespawnInThis`). The server asks for the saved point and the block above it when no applicable bed or anchor rule handles the spawn, including when a bed or anchor cannot set spawn here. `Some(true)` accepts the space, `Some(false)` refuses it, and `None` keeps the block's vanilla predicate. The state alone determines the answer; the host is read-only. This does not choose a bed or anchor's stand-up position (see `respawn_position`).
 */
public final class IsPossibleToRespawnIn {
    public static final String ID = "is_possible_to_respawn_in";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private IsPossibleToRespawnIn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
