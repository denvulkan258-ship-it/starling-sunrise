package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An enderman or a shulker is about to teleport on its own (`EntityTeleportEvent.EnderEntity`). A mod may move `target` or cancel. It is given the loop `context` of the side that ticks the entity (its registries, settings and mod list); it fires inside the tick's own AI step, before the teleport's own random draws, so it takes no `Host`.
 */
@SideAnnotation(Side.SERVER)
public interface EnderEntityTeleport {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void enderEntityTeleport(java.lang.Integer entity, java.lang.String kind, java.lang.Object from, java.lang.Object target, java.lang.Boolean cancel, CallbackInfo ci);
}