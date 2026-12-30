package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * This client heard that `collector` picked up `collected` (vanilla's `ClientPacketListener.handleTakeItemEntity`, the `ClientboundTakeItemEntityPacket`): an item, an experience orb, an arrow or a trident, taken by this player, another player or a mob. Told before the client plays the pickup sound, starts the pickup particle and shrinks or removes `collected`, so `host` still reads it (its stack, for an item). `amount` is the packet's count taken (`getAmount`): the items taken from an item's stack, 1 otherwise. Told only when this client tracks `collected`, as vanilla's handler acts only then (`if (from != null)`). `collector` is None when this client doesn't track the packet's collector; vanilla then flies the particle to this player instead. Only on a client of a server, a LAN guest included; a server's own pickups are `item_picked_up`, `pickup_xp` and `player_pickup_arrow`. Client-side; with no listener a pickup costs one flag check.
 */
public final class ClientTakeItemEntity {
    public static final String ID = "client_take_item_entity";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ClientTakeItemEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
