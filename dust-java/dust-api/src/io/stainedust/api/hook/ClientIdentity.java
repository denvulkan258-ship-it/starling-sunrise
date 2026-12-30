package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Choose what the client reports to the server at initial configuration (`ClientHandshakePacketListenerImpl.handleLoginFinished`, `ClientBrandRetriever.getClientModName`). Runs on the network thread once per join that reaches configuration. A transfer joins a new destination; play-to-configuration transitions and the integrated server do not fire it. [`ClientIdentityHost::server_address`] gives the original target, not the resolved host or port. This Host has no game state or packet sending. Return `None` to abstain. The first `Some` (by listener priority, then dependency order) replaces the whole default identity, including any extra payloads. With no answer the layer's identity is used, or `vanilla` with no extras if the layer has none. The brand goes first, then the returned payloads in order, then client information. The vanilla packet codec's limits apply. Reserved or transport-owned channels and encoding errors fail the join.
 */
public final class ClientIdentity {
    public static final String ID = "client_identity";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private ClientIdentity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
