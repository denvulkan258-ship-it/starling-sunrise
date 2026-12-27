package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MerchantsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Replaces offer `index` (a player trading with it is sent the new offers). False for an index past the end, a stale handle, or an offer without a real item in `base_cost_a` or `result` (o
 * Metodo: merchant_set_offer  |  assinatura: fn merchant_set_offer( &mut self, merchant: MerchantRef, index: u32, offer: MerchantOffer, ) -> Result<bool, StackWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface MerchantsBackendMut extends Host {
    // merchant_set_offer fn merchant_set_offer( &mut self, merchant: MerchantRef, index: u32, offer: MerchantOffer, ) -> Result<bool, StackWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}