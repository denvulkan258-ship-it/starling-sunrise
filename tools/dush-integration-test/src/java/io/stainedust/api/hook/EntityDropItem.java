package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob is about to drop `count` of `item` at `pos` (Bukkit's `EntityDropItemEvent`).
 */
@SideAnnotation(Side.SERVER)
public interface EntityDropItem {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityDropItem(java.lang.Integer entity, java.lang.String item, java.lang.Integer count, java.lang.Object pos, CallbackInfo ci);
}