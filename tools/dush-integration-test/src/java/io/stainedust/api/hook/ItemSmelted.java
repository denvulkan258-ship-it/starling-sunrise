package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `FurnaceResultSlot.checkTakeAchievements` ran at a furnace, blast furnace or smoker's result slot with a nonzero `removeCount` (NeoForge `PlayerEvent.ItemSmeltedEvent`): `player` is the live player handle, `stack` lends the stack vanilla passed there (`getSmelting`), and `amount_removed` is `removeCount` (`getAmountRemoved`). On the server it fires with `HostSide::Server` after the furnace awards its used recipes and pops experience (`AbstractFurnaceBlockEntity.awardUsedRecipesAndPopExperience`); on the client it fires with `HostSide::Client` during predicted menu clicks without awarding experience. A pickup or throw passes the taken stack and its count; a shift-click fires once with the pre-move stack and the count moved (`onQuickCraft`); a hotbar swap has `removeCount == 0` so the server awards experience without firing `item_smelted`. Both logical sides.
 */
@SideAnnotation(Side.BOTH)
public interface ItemSmelted {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void itemSmelted(java.lang.Object player, java.lang.Object stack, java.lang.Integer amountremoved, CallbackInfo ci);
}