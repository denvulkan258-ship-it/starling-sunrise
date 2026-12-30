package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's client answered a resource pack in play (vanilla's `ServerboundResourcePackPacket`): `status` is `Action`'s number, 0 successfully loaded, 1 declined, 2 failed download, 3 accepted, 4 downloaded, 5 invalid URL, 6 failed reload, 7 discarded. Heard when the packet arrives, after the server has handled it; it cannot be stopped. The player's state is swapped in, so the helpers and `PlayerRef::tell` work. The pack a dedicated server offers in the configuration (`resource-pack` in `server.properties`) is answered before the player has joined, and those answers are not heard. Once for each answer, on a server.
 */
public final class ResourcePackStatus {
    public static final String ID = "resource_pack_status";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ResourcePackStatusEvent";

    private ResourcePackStatus() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
