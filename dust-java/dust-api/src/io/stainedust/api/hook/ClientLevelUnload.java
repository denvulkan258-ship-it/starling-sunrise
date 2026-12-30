package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The client is dropping its level for `dimension` (`LevelEvent.Unload` from `Minecraft.setLevel`, `clearClientLevel`, and `disconnect`). On replacement, the new level's load is heard first, but `host.level(event.dimension)` still resolves the retiring level, and previously acquired handles can still read its chunks and available synchronized datapack registries in this callback. Reconfiguration, leaving a server, and quitting all unload the current level once. When quitting single player, this fires before halting its server. Client-side.
 */
public final class ClientLevelUnload {
    public static final String ID = "client_level_unload";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientLevelUnloadEvent";

    private ClientLevelUnload() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
