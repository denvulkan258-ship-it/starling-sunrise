package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `EnchantedBlockLootEvent`: a block's loot table is reading the level of `enchantment` on `tool` to decide what `state` at `pos` drops, in `ApplyBonusCount.run` or `BonusLevelTableCondition.test`. `level` starts as the tool's level, after `get_enchantment_level`; what is left in it is what that one count or condition uses, and the tool keeps its own. A `u32` can't be negative, the case `setEnchantmentLevel` refuses; one above 1024 counts as 1024, as vanilla's levels stop at 255 and a level sizes a formula's loop. `tool` is none for an empty hand or a break with no tool, and the read is still asked, at level 0. `entity` is `LootContextParams.THIS_ENTITY`: the player mining, the mob breaking the block, the blast's direct source (primed TNT, TNT cart, exploding mob, fireball, wither skull, end crystal), the enderman whose carried block drops, the source of `/loot ... mine`, the projectile that broke a chorus flower or a decorated pot, the villager harvesting, the ravager walking through a crop, or none for a break with no entity (a neighbour update, a piston, water, a trident through a speleothem). A boat through a lily pad also gives none, though vanilla names it. Asked once per read, so a table may ask several times per break, or not at all, and the table's draws stay in vanilla's order. It runs inside the roll, so it gets the read-only level host: no writes, no draws, and `entity` is a handle a listener can keep and compare but not read until it has a `Host`. Authoritative servers only. Use `get_enchantment_level` when the block doesn't matter. Tick-time effect: one `listened` test per roll when no mod listens.
 */
public final class EnchantedBlockLoot {
    public static final String ID = "enchanted_block_loot";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EnchantedBlockLootEvent";

    private EnchantedBlockLoot() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
