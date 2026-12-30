package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A login or allowed transfer reached the server, after the transfer and network protocol checks and before the login hello, authentication, or admission. Runs once on the server thread. There is no player or profile yet. `requested_host` is untrusted text, including any suffix after a NUL. Each listener sees the previous accepted rewrite; an allowed login keeps the final text verbatim, and `PlayerRef::virtual_host` reports it up to its first NUL. The 255 UTF-16 code-unit limit from `ClientIntentionPacket` and `Utf8String.read` applies only to decoding, not to a listener's rewrite. `requested_port`, `protocol_version` and `peer_ip` are the handshake's own values: each listener gets its own event with them, so no listener changes what the next one reads. `peer_ip` is the numeric transport address without a port, or `None` for an integrated server's memory connection. Rewriting the host does not change the peer address or bypass the normal login checks. Set `cancelled` to refuse login. The connection receives a login disconnect with `reason`, or the standard localized "Disconnected" text if the reason is unset, fails Text serialization validation, or is too long for the login disconnect's reason string (`ClientboundLoginDisconnectPacket`).
 */
public final class PlayerHandshake {
    public static final String ID = "player_handshake";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerHandshakeEvent";

    private PlayerHandshake() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
