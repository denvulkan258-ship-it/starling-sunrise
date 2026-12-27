package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ScoreboardBackend do Sunrise (espelho DUSH).
 * Side: server. `Objective.getName`: the borrowed name, or None for a stale handle.
 * Metodo: objective_name  |  assinatura: fn objective_name(&self, objective: ObjectiveRef) -> Option<&str>;
 */
@SideAnnotation(Side.SERVER)
public interface ScoreboardBackend extends Host {
    // objective_name fn objective_name(&self, objective: ObjectiveRef) -> Option<&str>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}