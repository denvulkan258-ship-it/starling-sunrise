package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ModStateHost do Sunrise (espelho DUSH).
 * Side: both. Engine capture adapter. Use `AttachmentQueries::capture` or `AttachmentQueries::query`.
 * Metodo: attachment_query  |  assinatura: fn attachment_query( &self, key: &AttachmentCaptureKey<'_>, ) -> Result<AttachmentBatch, AttachmentError>;
 */
@SideAnnotation(Side.BOTH)
public interface ModStateHost extends Host {
    // attachment_query fn attachment_query( &self, key: &AttachmentCaptureKey<'_>, ) -> Result<AttachmentBatch, AttachmentError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}