package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An enderman or a shulker is about to teleport on its own (`EntityTeleportEvent.EnderEntity`). A mod may move `target` or cancel. It is given the loop `context` of the side that ticks the entity (its registries, settings and mod list); it fires inside the tick's own AI step, before the teleport's own random draws, so it takes no `Host`.
 */
public final class EnderEntityTeleport {
    public static final String ID = "ender_entity_teleport";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EnderEntityTeleportEvent";

    private EnderEntityTeleport() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
