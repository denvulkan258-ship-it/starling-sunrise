package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A fire placed at `pos` (`state`) found an empty obsidian frame, `shape`, and is about to fill it with a nether portal (`BlockEvent.PortalSpawnEvent`, in `BaseFireBlock.onPlace`), in the Overworld or the Nether. Set `cancel` and no portal forms: the fire stays where it can survive, as without a frame. Server-side.
 */
public final class PortalSpawn {
    public static final String ID = "portal_spawn";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PortalSpawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
