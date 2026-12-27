package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ModStateServerHost do Sunrise (espelho DUSH).
 * Side: server. Validate the capture's transaction, if any, and residency in the current dimension immediately before an ordinary journaled attachment write. The token comes from a captured row, not fro
 * Metodo: attachment_validate_write  |  assinatura: fn attachment_validate_write( &self, token: AttachmentWriteToken, ) -> Result<(), AttachmentRowError>;
 */
@SideAnnotation(Side.SERVER)
public interface ModStateServerHost extends Host {
    // attachment_validate_write fn attachment_validate_write( &self, token: AttachmentWriteToken, ) -> Result<(), AttachmentRowError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}