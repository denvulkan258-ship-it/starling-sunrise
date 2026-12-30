package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `IItemExtension.makesPiglinsNeutral`: does `stack`, worn by `wearer`, keep calm piglins from targeting it, as gold armour does (`PiglinAi.isWearingSafeArmor`)? `neutral` arrives with vanilla's answer, whether the stack is in `#minecraft:piglin_safe_armor`; set it `true` to make the piece count as gold, `false` to make it not count though the tag lists it, or leave it to keep the tag's answer. Asked for each stack in a player's armour slots, in the order feet, legs, chest, head, until one counts. A player wearing a piece that counts is not the target a calm piglin picks (`NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD`); an angry piglin attacks anyway. Only the `ItemPart`s attached to `stack`'s item are asked. It is asked whenever the server builds a player's view for the mobs, several times a tick, so the answer must be a pure, fast function of `stack` and `wearer`. An item with no such part costs one table lookup. Server-side. The contract beyond the method's name and parameters is Sunrise's reading, not checked against NeoForge's.
 */
public final class MakesPiglinsNeutral {
    public static final String ID = "makes_piglins_neutral";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:MakesPiglinsNeutralEvent";

    private MakesPiglinsNeutral() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
