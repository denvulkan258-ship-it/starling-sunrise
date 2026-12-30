package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ClientInformationUpdatedEvent`: a server player's client sent new client information (language, view distance, chat, skin parts, main hand, filtering, listing, particles) in play. `old` and `new` are the values before and after this packet, one call per packet; they can be equal. The join's own information is reported too, once, just before `player_logged_in`, with `old` the defaults (`ClientInformation.createDefault`) and `new` what the client joined with, as NeoForge fires it when `ServerPlayer` first sets it. The player is not swapped in. Server-side.
 */
public final class ClientInformationUpdated {
    public static final String ID = "client_information_updated";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientInformationUpdatedEvent";

    private ClientInformationUpdated() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
