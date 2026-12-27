package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player's hit landed on the mob `entity` of type `kind` (`minecraft:zombie`), holding `stack`: where `Item.hurtEnemy` is called, before the post-attack enchantments and the weapon's wear. It only hears. Another player as the target is not told. Server-side, for every player of the world (the helpers read the acting one). Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
@SideAnnotation(Side.SERVER)
public interface HurtEnemy {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void hurtEnemy(java.lang.Object stack, java.lang.Integer entity, java.lang.String kind, CallbackInfo ci);
}