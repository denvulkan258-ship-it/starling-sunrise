package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An authoritative server committed a changed state through `Level.setBlock`. The world contains `new`; block side effects and neighbour updates follow. `flags` are the [`BlockUpdateFlags`](crate::BlockUpdateFlags) applied to the write that reached the level, not to any intermediate changes staged in a transaction. `KNOWN_SHAPE` skips the neighbour shape passes, not this notice. Each listener gets its own event.
 */
@SideAnnotation(Side.SERVER)
public interface BlockChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockChanged(java.lang.Object dimension, java.lang.Object pos, java.lang.Object old, java.lang.Object _new, java.lang.Object flags, CallbackInfo ci);
}