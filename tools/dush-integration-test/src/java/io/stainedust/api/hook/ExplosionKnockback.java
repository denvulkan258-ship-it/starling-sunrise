package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An explosion at `center` in `dimension`, about to break `blocks`, pushes `entity` (None for a player, whom `host.players().acting_player()` names): `ServerExplosion.hurtEntities`, after the knockback is calculated. Change `knockback_velocity` to change what is added to the entity's velocity; a player's client is sent the same. Wind bursts too, except dragons and end crystals. End crystals are also omitted from ordinary blasts: Sunrise removes them without a velocity to change. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ExplosionKnockback {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void explosionKnockback(java.lang.String dimension, java.lang.Object center, java.lang.Object blocks, java.util.Optional<java.lang.Integer> entity, java.lang.Object knockbackvelocity, CallbackInfo ci);
}