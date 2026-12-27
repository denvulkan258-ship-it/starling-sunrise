package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityActionsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Runs the command `line` (a leading slash allowed) with the entity as its source, as vanilla runs a portal's or a sign's command: `ServerPlayer.createCommandSourceStack` (another entity: 
 * Metodo: entity_run_command  |  assinatura: fn entity_run_command( &mut self, entity: EntityRef, line: &str, level: PermissionLevel, suppress_output: bool, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityActionsBackendMut extends Host {
    // entity_run_command fn entity_run_command( &mut self, entity: EntityRef, line: &str, level: PermissionLevel, suppress_output: bool, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}