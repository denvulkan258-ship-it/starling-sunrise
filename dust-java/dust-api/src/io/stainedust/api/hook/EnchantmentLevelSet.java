package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An enchanting table at `pos` drew the level of one offer (`EnchantmentMenu.slotsChanged`, after `getEnchantmentCost`): `offer` holds the server player whose table it is, the row (0 to 2), the power (bookshelves counted), the item and the level the row keeps. A draw below `row + 1` is already cleared to 0 (no offer) when the hook is asked, as NeoForge clears it before `EnchantmentLevelSetEvent`. Change `level` to change the offer: the row's cost is `level` as left, and 0 or less offers nothing. Asked for each row in order, before `prepare_item_enchant`. Server-side.
 */
public final class EnchantmentLevelSet {
    public static final String ID = "enchantment_level_set";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EnchantmentLevelSetEvent";

    private EnchantmentLevelSet() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
