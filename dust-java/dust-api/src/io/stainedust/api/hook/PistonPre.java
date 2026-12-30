package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, the piston at `piston` is about to push the blocks at `push` one step `direction` (`[0, 1, 0]` is up; pulling when it retracts, `extending` false) and destroy those at `destroy` (NeoForge's `PistonEvent.Pre`, in `PistonBaseBlock.moveBlocks`, once its structure resolved). Set `canceled` and nothing moves, as when the structure can't; a sticky piston then retracts without its block, and clients are sent the blocks rather than the retraction to replay. Diverges from upstream: `piston_move` is renamed to `piston_pre`, and `piston_post` is new.
 */
public final class PistonPre {
    public static final String ID = "piston_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PistonPreEvent";

    private PistonPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
