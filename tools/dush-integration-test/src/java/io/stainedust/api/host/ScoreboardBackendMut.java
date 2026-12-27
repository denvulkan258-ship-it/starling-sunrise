package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ScoreboardBackendMut do Sunrise (espelho DUSH).
 * Side: server. `Objective.setDisplayName`: viewers are sent the new name. `name` is bounded as every `Text` is: one deeper than 512 component nodes is refused with [`ObjectiveError::Text`] before any c
 * Metodo: objective_set_display_name  |  assinatura: fn objective_set_display_name( &mut self, objective: ObjectiveRef, name: Text, ) -> Result<(), ObjectiveError>;
 */
@SideAnnotation(Side.SERVER)
public interface ScoreboardBackendMut extends Host {
    // objective_set_display_name fn objective_set_display_name( &mut self, objective: ObjectiveRef, name: Text, ) -> Result<(), ObjectiveError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}