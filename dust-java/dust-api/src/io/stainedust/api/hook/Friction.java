package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The friction of `state` at `pos` (`IBlockExtension.getFriction`), for an optional entity handle. The state need not occupy that position. The read-only level host reads the side that made the query: blocks, states, light, fluids, weather, enabled features, tags and resident block entities, as the other level hosts do, without loading chunks. It has no container, shape or signal view and answers `None` for those. Block-entity handles are the side's own: a client's is not the server's, so answer from state both sides hold. Set `event.friction` to answer; it starts at the state's own coefficient. Any finite answer is used as given, as vanilla uses what `getFriction` returns; a non-finite one keeps that coefficient. Runs on both sides, including during client replay. Keep the answer a pure function of the event and the level reads.
 */
public final class Friction {
    public static final String ID = "friction";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private Friction() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
