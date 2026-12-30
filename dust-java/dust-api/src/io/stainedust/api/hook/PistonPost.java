package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, the piston at `piston` pushed the blocks at `push` one step `direction` (`[0, 1, 0]` is up; pulling when it retracts, `extending` false) and destroyed those at `destroy` (NeoForge's `PistonEvent.Post`, at the end of `PistonBaseBlock.moveBlocks`, after the neighbour updates). It only hears; `piston_pre` is the veto. Server-side. Diverges from upstream: `piston_move` is split into `piston_pre` and `piston_post`.
 */
public final class PistonPost {
    public static final String ID = "piston_post";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PistonPostEvent";

    private PistonPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
