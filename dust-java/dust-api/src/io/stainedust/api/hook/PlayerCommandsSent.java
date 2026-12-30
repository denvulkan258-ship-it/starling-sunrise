package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Filter the command tree just before it is sent to a live server player, including on join, on respawn, on dimension changes and on command refresh. Use `player` with the host to read the recipient and `tree.hide_where(...)` to select roots to omit from the permission-filtered tree. Aliases that redirect to removed commands are omitted too. This only changes command highlighting and completion on that client; it does not prevent execution. A client parses the tree it receives to find the arguments it must sign (NeoForge's `ClientPacketListener.sendCommand` does the same with the client command tree), so hiding a root that has signable arguments (`msg`, `say`, `me`, `teammsg`) leaves the player's client unable to sign them: it sends the command unsigned, and a server that enforces secure chat refuses it. Hide such a root only where that is acceptable; the server's signature enforcement is not relaxed. At join the handle has connection data before appearing in online player lists. A permission update exposes the new level; cross-dimension travel exposes the source dimension and position until the command tree has been sent.
 */
public final class PlayerCommandsSent {
    public static final String ID = "player_commands_sent";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerCommandsSentEvent";

    private PlayerCommandsSent() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
