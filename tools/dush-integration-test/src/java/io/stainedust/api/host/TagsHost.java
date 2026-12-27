package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host TagsHost do Sunrise (espelho DUSH).
 * The merged-tag service, using load-resolved block, item, fluid and tag keys.
 * Metodo: tags  |  assinatura: fn tags(&self) -> &dyn Tags;
 */
@SideAnnotation(Side.SERVER)
public interface TagsHost extends Host {
    // tags fn tags(&self) -> &dyn Tags;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}