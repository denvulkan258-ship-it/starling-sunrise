package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockBehaviour.getDestroyProgress(state, player, level, pos)`: the share of `state` that one tick of mining by `player` removes at `pos`, which the dig adds up until it reaches 1. Answer for your own block in place of the game's math (hardness, tool, harvest rule, efficiency, effects, block-break speed, submerged mining, the on-ground penalty and `player_break_speed`), as a block that mines like another overrides it in vanilla: leave `progress` unset to keep that math. `0.0` never breaks; `1.0` or more breaks at once. To mine as another block, ask `PlayerRef::destroy_progress` for that block's position and state from here, on the server (it takes a server host): inside this answer that query gives the game's own math for the state and asks no Part again, so a chain of answers cannot run without bound. Asked on both sides wherever the dig's progress is, so a client predicts it: register the mod on both and answer the same from both. A client without the mod predicts the game's math, and the server's dig decides. Every tick of a dig asks it: keep it short.
 */
@SideAnnotation(Side.BOTH)
public interface DestroyProgress {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void destroyProgress(java.lang.Object player, java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Float> progress, CallbackInfo ci);
}