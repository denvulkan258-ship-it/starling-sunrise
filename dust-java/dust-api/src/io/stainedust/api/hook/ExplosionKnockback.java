package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An explosion at `center` in `dimension`, about to break `blocks`, pushes `entity` (None for a player, whom `host.players().acting_player()` names): `ServerExplosion.hurtEntities`, after the knockback is calculated. Change `knockback_velocity` to change what is added to the entity's velocity; a player's client is sent the same. Wind bursts too, except dragons and end crystals. End crystals are also omitted from ordinary blasts: Sunrise removes them without a velocity to change. Server-side.
 */
public final class ExplosionKnockback {
    public static final String ID = "explosion_knockback";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ExplosionKnockbackEvent";

    private ExplosionKnockback() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
