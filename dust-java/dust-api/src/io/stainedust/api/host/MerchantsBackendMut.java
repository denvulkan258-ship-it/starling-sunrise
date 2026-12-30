package io.stainedust.api.host;

/**
 * Sunrise host area interface: MerchantsBackendMut (7 methods).
 */
public interface MerchantsBackendMut {
    /** Side: server | Area: merchants | Rust: {@code fn merchant_set_offer( &mut self, merchant: MerchantRef, index: u32, offer: MerchantOffer, ) -> Result<bool, StackWriteError>;} */
    Object merchant_set_offer(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_add_offer( &mut self, merchant: MerchantRef, offer: MerchantOffer, ) -> Result<bool, StackWriteError>;} */
    Object merchant_add_offer(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_remove_offer(&mut self, merchant: MerchantRef, index: u32) -> bool;} */
    Object merchant_remove_offer(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_set_profession(&mut self, merchant: MerchantRef, profession: &str) -> bool;} */
    Object merchant_set_profession(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_set_level(&mut self, merchant: MerchantRef, level: i32) -> bool;} */
    Object merchant_set_level(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_set_villager_type(&mut self, merchant: MerchantRef, kind: &str) -> bool;} */
    Object merchant_set_villager_type(Object... args);

    /** Side: server | Area: merchants | Rust: {@code fn merchant_set_xp(&mut self, merchant: MerchantRef, xp: i32) -> bool;} */
    Object merchant_set_xp(Object... args);
}
