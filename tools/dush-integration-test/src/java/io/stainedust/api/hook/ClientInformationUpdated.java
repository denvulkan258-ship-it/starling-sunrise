package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ClientInformationUpdatedEvent`: a server player's client sent new client information (language, view distance, chat, skin parts, main hand, filtering, listing, particles) in play. `old` and `new` are the values before and after this packet, one call per packet; they can be equal. The join's own information is reported too, once, just before `player_logged_in`, with `old` the defaults (`ClientInformation.createDefault`) and `new` what the client joined with, as NeoForge fires it when `ServerPlayer` first sets it. The player is not swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ClientInformationUpdated {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientInformationUpdated(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.String name, java.lang.Object old, java.lang.Object _new, CallbackInfo ci);
}