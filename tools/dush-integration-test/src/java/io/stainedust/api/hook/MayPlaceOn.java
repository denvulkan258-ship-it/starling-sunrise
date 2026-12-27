package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `VegetationBlock.mayPlaceOn` for the plant `state` on `ground` at `ground_pos`. The plant inherits vegetation rules from its template or opts into them in its block declaration. Only when the soil's `can_sustain_plant` leaves the decision to the plant does this method answer what it can stand on. Answer only for your own blocks. The level is read-only. Asked on both sides, as vanilla asks it: a client asks it from its placement prediction and its own shape updates, with its loaded copy of the level (match `LevelSide`). Reads a client can't answer, tag tests among them, are `None` there, and `BlockEntityPartState::state_in` gives its default: never answer from those as if they were the server's. Answer `None` on a client where only a server can decide: the plant's default rule then predicts, and the server still decides. Version 2 is catalog metadata; rebuild for the `LevelSide` signature. A disabled owner's subscribed rule preserves a plant of this type already at the position or settling there, but does not authorize a new planting.
 */
@SideAnnotation(Side.BOTH)
public interface MayPlaceOn {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void mayPlaceOn(java.lang.Object dimension, java.lang.Object state, java.lang.Object ground, java.lang.Object groundpos, java.util.Optional<java.lang.Boolean> may, java.lang.Boolean inert, CallbackInfo ci);
}