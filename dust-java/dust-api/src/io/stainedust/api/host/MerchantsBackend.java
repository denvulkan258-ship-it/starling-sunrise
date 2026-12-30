package io.stainedust.api.host;

/**
 * Sunrise host area interface: MerchantsBackend (6 methods).
 */
public interface MerchantsBackend {
    /** Side: server | Area: merchants | Rust: {@code fn merchant_offers(&self, merchant: MerchantRef) -> Option<Vec<MerchantOffer>>;} */
    Object merchant_offers(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_trading_player(&self, merchant: MerchantRef) -> Option<PlayerRef>;} */
    Object merchant_trading_player(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_profession(&self, merchant: MerchantRef) -> Option<String>;} */
    Object merchant_profession(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_level(&self, merchant: MerchantRef) -> Option<i32>;} */
    Object merchant_level(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_villager_type(&self, merchant: MerchantRef) -> Option<String>;} */
    Object merchant_villager_type(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_xp(&self, merchant: MerchantRef) -> Option<i32>;} */
    Object merchant_xp(Object... args);
}
