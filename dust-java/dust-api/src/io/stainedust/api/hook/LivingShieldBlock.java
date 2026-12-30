package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `LivingShieldBlockEvent`: entity `entity` of type `kind` (`minecraft:player`, `minecraft:zombie`) is hit for `damage` from `source` (its type and entities, as `native_living_incoming_damage` names them), and `LivingEntity.applyItemBlocking` is about to resolve what a raised `blocks_attacks` item stops. Every hit with damage asks, raised item or not: `original_blocked` is whether vanilla blocks (only a player raises one). Change `block`: `blocked` makes the entity block or not (a block forced on a hit vanilla lets through stops all of it), `blocked_damage` what is stopped (kept within 0 and `damage`) and `shield_damage` the durability a raised item loses (below 0: vanilla's `itemDamage` of what is stopped). Set `blocked` to false and nothing is blocked, as NeoForge's `setBlocked(false)`; the event has no cancel. The host is the hit's (`HitHost`): its blocks, random and own attachments, level sounds, and the own random of the entities the hit lends.
 */
public final class LivingShieldBlock {
    public static final String ID = "living_shield_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingShieldBlockEvent";

    private LivingShieldBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
