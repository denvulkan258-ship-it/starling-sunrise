package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's or mob's ender pearl is about to teleport its `owner` (`EntityTeleportEvent.EnderPearl`, `ThrownEnderpearl.onHit`). `owner` is the live entity handle, `pearl` its projectile id, `from` the owner's feet and `target` the pearl's previous position. A mod may move the target; non-finite changes keep the original spot. Canceling leaves the owner in place with no teleport sound, damage or endermite roll; the pearl is used up. Player owners keep their acting-player context and mutable fall `damage` (5; nonpositive causes no health loss, but zero remains a hit attempt that asks the invulnerability predicate). Mob owners take no fall damage and make no endermite draw; their `damage` starts at zero and is player-only. An owner moved, removed, killed or put to sleep by a listener is not moved again using the old decision. The impact hook still hears the hit. What the pearl hit (`getHitResult`), in `projectile_impact`'s shape: the entity `hit_entity` (a dragon part is the dragon), or, with it None, the block `hit_block` on its `hit_face` (the face's normal); `hit_at` is the hit point. For an entity, `hit_block` is the cell of `hit_at` and `hit_face` is `[0, 0, 0]`.
 */
@SideAnnotation(Side.SERVER)
public interface EnderPearlTeleport {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void enderPearlTeleport(java.lang.Object owner, java.lang.Integer pearl, java.lang.Object from, java.lang.Object target, java.lang.Float damage, java.lang.Boolean cancel, java.util.Optional<java.lang.Integer> hitentity, java.lang.Object hitblock, java.lang.Object hitface, java.lang.Object hitat, CallbackInfo ci);
}