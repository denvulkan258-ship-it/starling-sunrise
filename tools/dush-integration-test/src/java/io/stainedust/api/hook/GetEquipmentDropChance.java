package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A dying mob `entity` of `kind` is about to roll its drop chance for the item `stack` in `slot` (`Mob.dropCustomDeathLoot`, NeoForge's `GetEquipmentDropChanceEvent`). `original_chance` is `DropChances.byEquipment`; `chance` starts as the chance after the enchantments of the attacker and the victim (`getOriginalChance` and `getDropChance`); change `chance` (1.0 or more always drops, 0 or less never does). `preserved` is `DropChances.isPreserved`: the slot drops without a player kill, whatever the mod chooses. Each slot is asked at its own point of the loop, after the mob's loot table was rolled and just before the slot's roll, only when it holds an item and its recorded chance isn't 0, in `EquipmentSlot` order. The roll is drawn whatever the chance is, so the mob's random follows vanilla's order. `source` and `recently_hit` are as in `native_living_drops`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface GetEquipmentDropChance {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void getEquipmentDropChance(java.lang.Integer entity, java.lang.String kind, java.lang.Object slot, java.lang.Object source, java.lang.Boolean recentlyhit, java.lang.Object stack, java.lang.Float originalchance, java.lang.Boolean preserved, java.lang.Float chance, CallbackInfo ci);
}