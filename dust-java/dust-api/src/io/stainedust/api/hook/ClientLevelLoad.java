package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The client made a new level for `dimension` (NeoForge's `LevelEvent.Load` from the `ClientLevel` constructor): on joining a server, single player's own included, and on changing dimension. `host.level(event.dimension)` resolves the new level before it is installed. The new level can read datapack registries already synchronized by the server; its chunks arrive later. On replacement, `client_level_unload` follows while the retiring level and its own handles still resolve. Client-side, on the window; the server's levels have `level_load`.
 */
public final class ClientLevelLoad {
    public static final String ID = "client_level_load";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientLevelLoadEvent";

    private ClientLevelLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
