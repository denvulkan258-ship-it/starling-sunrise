package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A custom entry of the stack's effective `consumable`, in list order, interleaved with built-in effects. `stack` is the read-only snapshot before consumption shrinks it, including components. `user` is the player or mob consuming the stack. The kind's subscriber is bound when the definition is decoded. Nested applications run in call order, including another entry of the same kind. A panic in the callback disables that callback for the session; later effects still run. An unwind from delegated engine work propagates without disabling the calling consume callback. Other listeners keep their own containment policy. Register a custom kind's save codec and Wire value with `Registrar::register_consume_effect_type` before placing it in a stack that will be sent to a client. A registered kind's `data` holds the canonical fields returned by its save codec, with their exact NBT types.
 */
public final class ConsumeEffect {
    public static final String ID = "consume_effect";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ConsumeEffectEvent";

    private ConsumeEffect() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
