package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityDamageBackendMut do Sunrise (espelho DUSH).
 * Side: server. Roll this live entity's death loot table as `LivingEntity.dropFromLootTable`, but return the stacks without killing the entity, dropping items or experience, or taking its equipment. Onl
 * Metodo: entity_roll_death_loot  |  assinatura: fn entity_roll_death_loot( &mut self, entity: EntityRef, table: Option<&Identifier>, source: LootDamageSource<'_>, last_damage_player: Option<PlayerRef>, ) -> Result<Vec<ItemStack>, DeathLootError>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityDamageBackendMut extends Host {
    // entity_roll_death_loot fn entity_roll_death_loot( &mut self, entity: EntityRef, table: Option<&Identifier>, source: LootDamageSource<'_>, last_damage_player: Option<PlayerRef>, ) -> Result<Vec<ItemStack>, DeathLootError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}