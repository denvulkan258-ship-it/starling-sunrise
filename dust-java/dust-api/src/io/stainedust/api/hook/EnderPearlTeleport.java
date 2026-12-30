package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's or mob's ender pearl is about to teleport its `owner` (`EntityTeleportEvent.EnderPearl`, `ThrownEnderpearl.onHit`). `owner` is the live entity handle, `pearl` its projectile id, `from` the owner's feet and `target` the pearl's previous position. A mod may move the target; non-finite changes keep the original spot. Canceling leaves the owner in place with no teleport sound, damage or endermite roll; the pearl is used up. Player owners keep their acting-player context and mutable fall `damage` (5; nonpositive causes no health loss, but zero remains a hit attempt that asks the invulnerability predicate). Mob owners take no fall damage and make no endermite draw; their `damage` starts at zero and is player-only. An owner moved, removed, killed or put to sleep by a listener is not moved again using the old decision. The impact hook still hears the hit. What the pearl hit (`getHitResult`), in `projectile_impact`'s shape: the entity `hit_entity` (a dragon part is the dragon), or, with it None, the block `hit_block` on its `hit_face` (the face's normal); `hit_at` is the hit point. For an entity, `hit_block` is the cell of `hit_at` and `hit_face` is `[0, 0, 0]`.
 */
public final class EnderPearlTeleport {
    public static final String ID = "ender_pearl_teleport";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EnderPearlTeleportEvent";

    private EnderPearlTeleport() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
