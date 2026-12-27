package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MerchantsBackend do Sunrise (espelho DUSH).
 * Side: server. `AbstractVillager.getOffers`, as they are now (a copy). Offers not rolled yet read as empty: they are rolled when a player first trades, or by `add_offer`; reading never draws a random.
 * Metodo: merchant_offers  |  assinatura: fn merchant_offers(&self, merchant: MerchantRef) -> Option<Vec<MerchantOffer>>;
 */
@SideAnnotation(Side.SERVER)
public interface MerchantsBackend extends Host {
    // merchant_offers fn merchant_offers(&self, merchant: MerchantRef) -> Option<Vec<MerchantOffer>>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}