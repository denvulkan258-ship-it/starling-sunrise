package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `living_death_message` is asked for the death message a tamed mob sends its owner (`TamableAnimal.die`), once the message is built and only when it would be sent (owner online, `show_death_messages` on). `message` holds the text: replace it, or set it to `None` to tell the owner nothing. Every mod is asked in order. Server and host.
 */
@SideAnnotation(Side.SERVER)
public interface LivingDeathMessage {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void livingDeathMessage(java.lang.Integer entity, java.lang.String kind, java.util.Optional<java.lang.Object> message, CallbackInfo ci);
}