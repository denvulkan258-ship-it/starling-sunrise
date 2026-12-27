package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob or server player is about to die (NeoForge's `LivingDeathEvent`, vanilla's `LivingEntity.die`): its health has run out, and the loot, experience and death message have not run. `entity` is its id and `kind` its type (`minecraft:zombie`, `minecraft:player`). `source` and `weapon` are the complete killing blow, as `living_incoming_damage` saw it, including the causing player, direct projectile and weapon components. A server player's lethal fall is heard on the landing body before its fall distance is reset. A lethal pufferfish sting is heard before the fish applies that sting's poison or stings the next mob. A projectile's killing blow is heard before on-hit follow-ups; a mount or passenger's killing blow is heard before falling on to the next rider. Cancellation skips death and loot without changing the listener's health: heal it to keep it alive; at health <= 0 its body is removed after 20 ticks. Armor stands, boats and other non-mob entities are not told.
 */
@SideAnnotation(Side.SERVER)
public interface LivingDeath {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingDeath(java.lang.Integer entity, java.lang.String kind, java.lang.Object source, java.util.Optional<java.lang.Object> weapon, java.lang.Boolean cancel, CallbackInfo ci);
}