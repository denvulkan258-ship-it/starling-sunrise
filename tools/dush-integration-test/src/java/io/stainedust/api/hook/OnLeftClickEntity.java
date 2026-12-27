package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IItemExtension.onLeftClickEntity`: `player` (the acting player's UUID), holding `stack` in the main hand, is about to attack the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:cow`, `minecraft:player`, `minecraft:item_frame`): where `Player.attack` starts, once the global `attack_entity` let the blow through and before any damage, knockback, enchantment effect, `hurt_enemy` or the weapon's wear. Set `canceled` and the attack ends there: the target is not hurt, `hurt_enemy` does not fire and the stack takes no wear. Only the `ItemPart`s attached to `stack`'s item are asked. Server-side, for every player of the world (the helpers read the acting one). Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
@SideAnnotation(Side.SERVER)
public interface OnLeftClickEntity {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void onLeftClickEntity(java.math.BigInteger player, java.lang.Object stack, java.lang.Integer entity, java.lang.String kind, java.lang.Boolean canceled, CallbackInfo ci);
}