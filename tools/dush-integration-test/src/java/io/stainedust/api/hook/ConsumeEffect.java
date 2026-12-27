package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A custom entry of the stack's effective `consumable`, in list order, interleaved with built-in effects. `stack` is the read-only snapshot before consumption shrinks it, including components. `user` is the player or mob consuming the stack. The kind's subscriber is bound when the definition is decoded. Nested applications run in call order, including another entry of the same kind. A panic in the callback disables that callback for the session; later effects still run. An unwind from delegated engine work propagates without disabling the calling consume callback. Other listeners keep their own containment policy. Register a custom kind's save codec and Wire value with `Registrar::register_consume_effect_type` before placing it in a stack that will be sent to a client. A registered kind's `data` holds the canonical fields returned by its save codec, with their exact NBT types.
 */
@SideAnnotation(Side.SERVER)
public interface ConsumeEffect {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void consumeEffect(java.lang.String kind, java.lang.Object data, java.lang.Object stack, java.lang.Object user, CallbackInfo ci);
}