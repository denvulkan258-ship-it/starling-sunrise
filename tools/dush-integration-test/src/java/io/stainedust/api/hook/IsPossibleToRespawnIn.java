package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether a player can respawn inside `state` at a forced spawn point (`Block.isPossibleToRespawnInThis`). The server asks for the saved point and the block above it when no applicable bed or anchor rule handles the spawn, including when a bed or anchor cannot set spawn here. `Some(true)` accepts the space, `Some(false)` refuses it, and `None` keeps the block's vanilla predicate. The state alone determines the answer; the host is read-only. This does not choose a bed or anchor's stand-up position (see `respawn_position`).
 */
@SideAnnotation(Side.SERVER)
public interface IsPossibleToRespawnIn {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void isPossibleToRespawnIn(java.lang.Object state, java.util.Optional<java.lang.Boolean> answer, CallbackInfo ci);
}