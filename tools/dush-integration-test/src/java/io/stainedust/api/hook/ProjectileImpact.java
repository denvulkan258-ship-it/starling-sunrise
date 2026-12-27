package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A projectile hit something (NeoForge's `ProjectileImpactEvent`, posted where vanilla's projectile has found what it meets, before the hit acts): `projectile` (its entity id) of type `kind` (`minecraft:arrow`), shot by `owner` (a mob's or a player's entity id, 0 for none) in the level `dimension`. It hit the entity `entity` of type `entity_kind` (a player is `minecraft:player`; a dragon's part is `minecraft:ender_dragon`), or, with `entity` None, the block at `block` on its `face` (the face's normal, `[0, 1, 0]` for the top), at the point `at`. Set `canceled` and the impact does not happen: no damage, no knockback, no sound, no block reaction, the arrow does not stick, a pearl does not teleport, a potion or a fireball does not burst. Cancellation alone leaves the projectile alive. Resolve the live owner with `host.entity(event.projectile)` and call `EntityRef::discard` to consume it instead. Removal suppresses the hit even if the event is not canceled. A decision invalidated by listener writes is not recomputed. A flying bobber skips hooking and redirection to the hit point, but its ordinary move still stops against solid blocks. Water is not an impact. Bobbers notify before vanilla's entity deflection and world-border bounce; rockets notify after deflection and cancellation skips their impact explosion only. Covers arrows, tridents, thrown items, fireballs, wither skulls, wind charges, llama spit, shulker bullets, bobbers and rockets. Other families skip breeze deflections and hits on wind charges. A dragon part or End crystal is told by the id of the dragon or crystal. Server-side. Version 3 fires whenever a mod subscribes to `projectile_impact` directly (the separate `hears_projectile_impacts` opt-in poll hook is removed); version 2 added bobbers and rockets.
 */
@SideAnnotation(Side.SERVER)
public interface ProjectileImpact {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void projectileImpact(java.lang.String dimension, java.lang.Integer projectile, java.lang.String kind, java.lang.Integer owner, java.util.Optional<java.lang.Integer> entity, java.lang.String entitykind, java.lang.Object block, java.lang.Object face, java.lang.Object at, java.lang.Boolean canceled, CallbackInfo ci);
}