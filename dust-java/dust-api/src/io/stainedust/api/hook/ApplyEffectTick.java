package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `MobEffect.applyEffectTick`: the content mod's resolved `EffectKey` `effect` acts on `entity` in `dimension` (`minecraft:overworld`). Clear `keep` and the effect ends now, before it counts down. `entity` is a mob's `Entity.getId`, None for a player (`host.players().acting_player()` says who). It runs inside the entity's tick: a mob's world borrows the game there, so the game is read-only, and it does not hold the ticking mobs, nor the player's effects. `holder` identifies the holder; Host reads of a mob holder are unavailable while it is ticking. Queued changes apply after the hook; clearing `keep` ends the effect. `active_effects` is the holder's live active-effect snapshot at this point in the pass; `has_effect(key)` reads it, reflecting removals earlier in the pass. The current level's game rules remain readable through `host.level(dimension)`. Called only when this Part's own cadence requests it. All Parts see the same snapshots; their queued changes apply in Part order afterward (with the declaring package's — or, for a `served_by` content package, its serving native host's — Parts running first). On mobs, each queued hurt finishes its damage, death or protection, and `living_damage_post` before the next queued change or the effect countdown. Clearing `keep` skips later Parts. Server-side.
 */
public final class ApplyEffectTick {
    public static final String ID = "apply_effect_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "MobEffectPart";
    public static final String EVENT = "event:ApplyEffectTickEvent";

    private ApplyEffectTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
