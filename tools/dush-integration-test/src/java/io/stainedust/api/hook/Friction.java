package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The friction of `state` at `pos` (`IBlockExtension.getFriction`), for an optional entity handle. The state need not occupy that position. The read-only level host reads the side that made the query: blocks, states, light, fluids, weather, enabled features, tags and resident block entities, as the other level hosts do, without loading chunks. It has no container, shape or signal view and answers `None` for those. Block-entity handles are the side's own: a client's is not the server's, so answer from state both sides hold. Set `event.friction` to answer; it starts at the state's own coefficient. Any finite answer is used as given, as vanilla uses what `getFriction` returns; a non-finite one keeps that coefficient. Runs on both sides, including during client replay. Keep the answer a pure function of the event and the level reads.
 */
@SideAnnotation(Side.BOTH)
public interface Friction {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void friction(java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> entity, java.lang.Float friction, CallbackInfo ci);
}