package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IItemExtension.onLeftClickEntity`: `player` (the acting player's UUID), holding `stack` in the main hand, is about to attack the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:cow`, `minecraft:player`, `minecraft:item_frame`): where `Player.attack` starts, once the global `attack_entity` let the blow through and before any damage, knockback, enchantment effect, `hurt_enemy` or the weapon's wear. Set `canceled` and the attack ends there: the target is not hurt, `hurt_enemy` does not fire and the stack takes no wear. Only the `ItemPart`s attached to `stack`'s item are asked. Server-side, for every player of the world (the helpers read the acting one). Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class OnLeftClickEntity {
    public static final String ID = "on_left_click_entity";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:OnLeftClickEntityEvent";

    private OnLeftClickEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
