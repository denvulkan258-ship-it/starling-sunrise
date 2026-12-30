package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player's hit landed on the mob `entity` of type `kind` (`minecraft:zombie`), holding `stack`: where `Item.hurtEnemy` is called, before the post-attack enchantments and the weapon's wear. It only hears. Another player as the target is not told. Server-side, for every player of the world (the helpers read the acting one). Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class HurtEnemy {
    public static final String ID = "hurt_enemy";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:HurtEnemyEvent";

    private HurtEnemy() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
