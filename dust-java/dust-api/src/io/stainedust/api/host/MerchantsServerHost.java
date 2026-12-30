package io.stainedust.api.host;

/**
 * Sunrise host area interface: MerchantsServerHost (1 methods).
 */
public interface MerchantsServerHost {
    /** Side: server | Area: merchants | Rust: {@code fn merchant(&self, entity: EntityRef) -> Option<MerchantRef>;} */
    Object merchant(Object... args);
}
