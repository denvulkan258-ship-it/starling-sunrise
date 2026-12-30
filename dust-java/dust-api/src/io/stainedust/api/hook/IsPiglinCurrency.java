package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `IItemExtension.isPiglinCurrency`: is `stack` barter currency to a piglin (`PiglinAi.isBarterCurrency`)? `currency` arrives with vanilla's answer, whether the stack is a `minecraft:gold_ingot`; set it `true` to make the stack currency, `false` to refuse it (a gold ingot included), or leave it to keep vanilla's answer. Asked where vanilla asks: whether a piglin wants a stack on the ground (currency is wanted whenever its off hand holds no `#minecraft:piglin_loved` item, with no inventory-space check); whether an adult piglin that isn't admiring takes the stack from a player's hand, on the server and in the client's prediction of that click; and when a piglin stops holding the item it admired, where an adult barters currency (`minecraft:gameplay/piglin_bartering`, thrown toward the nearest player) after admiring it, loses it when hit, and equips or keeps anything else. A currency stack picked up from the ground is admired, and so bartered, only when it is also in `#minecraft:piglin_loved`, as vanilla admires loved items only; otherwise the piglin equips or keeps it. Only the `ItemPart`s attached to `stack`'s item are asked, on both sides, so register the part on both for the client's prediction to agree with the server: answer from the stack alone, and fast. An item with no such part costs one table lookup. The contract beyond the method's name and parameters is Sunrise's reading, not checked against NeoForge's.
 */
public final class IsPiglinCurrency {
    public static final String ID = "is_piglin_currency";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:IsPiglinCurrencyEvent";

    private IsPiglinCurrency() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
