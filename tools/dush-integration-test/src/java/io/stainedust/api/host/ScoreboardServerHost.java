package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ScoreboardServerHost do Sunrise (espelho DUSH).
 * Side: server. `Scoreboard.getObjective`: the objective with that name, or None. The name is any string; saved objectives are there from the world's start.
 * Metodo: objective  |  assinatura: fn objective(&self, name: &str) -> Option<ObjectiveRef>;
 */
@SideAnnotation(Side.SERVER)
public interface ScoreboardServerHost extends Host {
    // objective fn objective(&self, name: &str) -> Option<ObjectiveRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}