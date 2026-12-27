package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `MobEffect.applyEffectTick`: the content mod's resolved `EffectKey` `effect` acts on `entity` in `dimension` (`minecraft:overworld`). Clear `keep` and the effect ends now, before it counts down. `entity` is a mob's `Entity.getId`, None for a player (`host.players().acting_player()` says who). It runs inside the entity's tick: a mob's world borrows the game there, so the game is read-only, and it does not hold the ticking mobs, nor the player's effects. `holder` identifies the holder; Host reads of a mob holder are unavailable while it is ticking. Queued changes apply after the hook; clearing `keep` ends the effect. `active_effects` is the holder's live active-effect snapshot at this point in the pass; `has_effect(key)` reads it, reflecting removals earlier in the pass. The current level's game rules remain readable through `host.level(dimension)`. Called only when this Part's own cadence requests it. All Parts see the same snapshots; their queued changes apply in Part order afterward (with the declaring package's — or, for a `served_by` content package, its serving native host's — Parts running first). On mobs, each queued hurt finishes its damage, death or protection, and `living_damage_post` before the next queued change or the effect countdown. Clearing `keep` skips later Parts. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ApplyEffectTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void applyEffectTick(java.lang.Object effect, java.lang.String dimension, java.util.Optional<java.lang.Integer> entity, java.lang.Integer amplifier, java.lang.Object holder, java.lang.Float health, java.lang.Float maxhealth, java.util.Optional<java.lang.Object> food, java.lang.Object activeeffects, java.util.List<java.lang.Object> changes, java.lang.Boolean keep, java.lang.Integer tickcount, java.lang.Object makecall, CallbackInfo ci);
}