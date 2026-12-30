package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player enchanted `item` at an enchanting table (`EnchantmentMenu.clickMenuButton`): `enchantments` are the ones it was given, in order, as (id, level). `item` is the enchanted stack (an enchanted book for a book). Fires after the levels are paid, before `enchant_item`. Server-side.
 */
public final class PlayerEnchantItem {
    public static final String ID = "player_enchant_item";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerEnchantItemEvent";

    private PlayerEnchantItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
