package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A play packet from the server reached the window's game, decoded, just before the game handles it (`Connection.genericsFtw` handing it to `ClientPacketListener`): every packet of the play phase, custom payloads included, in the order the server sent them. Control packets are not heard, whether standalone or bundled: keep-alives, chunk batch starts and finishes, bundle delimiters, resource pack pushes and pops, cookies, server links, transfers, disconnects, the configuration switch, `minecraft:brand` and far terrain tiles; neither is the configuration phase. Read-only: the game handles the packet as it would without the mod. Client-side, on any server, single player's own included. With no listener, the receive path checks one flag and builds no view. Every packet exposes its protocol type id (`&Identifier`). Custom payloads also expose their channel (`&str`) and raw bytes (`&[u8]`); no other decoded fields or mutable bytes cross the API. The immutable `ClientPacket<'_>` view is valid only for the callback; copy what you store (`id.clone()`, `channel.to_owned()`, `data.to_vec()`). A panic is logged and shown in an error toast naming the mod, disables only that mod's `client_packet` callback for the session, and does not stop later listeners. Reassigning `event.packet` only changes this listener's event; later listeners see the original packet.
 */
public final class ClientPacket {
    public static final String ID = "client_packet";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientPacketEvent";

    private ClientPacket() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
