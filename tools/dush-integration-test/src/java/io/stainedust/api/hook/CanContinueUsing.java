package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `IItemExtension.canContinueUsing`: does the use of `stack`, the stack it began with (vanilla's `useItem`), go on now that the used `hand` holds `held`? `entity` is the user's id, as in `living_entity_use_item_start`. `can_continue` arrives with vanilla's answer (`ItemStack.isSameItem(held, stack)`). `true` goes on with `held` as the use's stack; `false` stops the use without a release. Asked each tick of a use, where `LivingEntity.updatingUsingItem` starts and before `living_entity_use_item_tick`, on the server and on a server's client. Not asked for an emptied hand, which stops the use, nor for a hotbar switch, which stops a main-hand use before any item check. Only the `ItemPart`s attached to `stack`'s item are asked.
 */
@SideAnnotation(Side.BOTH)
public interface CanContinueUsing {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void canContinueUsing(java.lang.Object stack, java.lang.Object held, java.util.Optional<java.lang.Integer> entity, java.lang.Object hand, java.lang.Boolean cancontinue, CallbackInfo ci);
}