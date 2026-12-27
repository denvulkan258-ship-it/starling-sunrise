package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ScoreboardClientHost do Sunrise (espelho DUSH).
 * Side: client. Borrows the live board sent to this client (`ClientLevel.getScoreboard`). `Ok(None)` means no logged-in client world; a logged-in world with an empty board still returns a view. An unava
 * Metodo: client_scoreboard  |  assinatura: fn client_scoreboard(&self) -> Result<Option<&dyn ClientScoreboard>, ClientSessionReadError>;
 */
@SideAnnotation(Side.CLIENT)
public interface ScoreboardClientHost extends Host {
    // client_scoreboard fn client_scoreboard(&self) -> Result<Option<&dyn ClientScoreboard>, ClientSessionReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}