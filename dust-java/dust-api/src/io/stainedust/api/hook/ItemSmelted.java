package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `FurnaceResultSlot.checkTakeAchievements` ran at a furnace, blast furnace or smoker's result slot with a nonzero `removeCount` (NeoForge `PlayerEvent.ItemSmeltedEvent`): `player` is the live player handle, `stack` lends the stack vanilla passed there (`getSmelting`), and `amount_removed` is `removeCount` (`getAmountRemoved`). On the server it fires with `HostSide::Server` after the furnace awards its used recipes and pops experience (`AbstractFurnaceBlockEntity.awardUsedRecipesAndPopExperience`); on the client it fires with `HostSide::Client` during predicted menu clicks without awarding experience. A pickup or throw passes the taken stack and its count; a shift-click fires once with the pre-move stack and the count moved (`onQuickCraft`); a hotbar swap has `removeCount == 0` so the server awards experience without firing `item_smelted`. Both logical sides.
 */
public final class ItemSmelted {
    public static final String ID = "item_smelted";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemSmeltedEvent";

    private ItemSmelted() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
