package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server entity was moved by a same-level teleport command, after its position changed. `entity` is its network id; `from` and `to` are coordinates in `dimension`. This hook reports command teleports that use Sunrise's same-level target path; it does not change vanilla's movement.
 */
public final class EntityTeleport {
    public static final String ID = "entity_teleport";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EntityTeleportEvent";

    private EntityTeleport() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
