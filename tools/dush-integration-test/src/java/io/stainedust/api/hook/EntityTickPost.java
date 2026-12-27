package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The entity `entity` of type `kind` ticked in the level `dimension` (NeoForge's `EntityTickEvent.Post`): one `entity_tick_pre` was told and did not cancel, including one that died or was removed in its tick. Every observed entity is bracketed individually right after its own tick. Told where `entity_tick_pre` is, on the server and on a client (`host` says which side). Version 4 fires whenever a mod subscribes to `entity_tick_post` directly (removing the `entity_tick_listened` opt-in poll hook, the `entity_tick_each` / `entity_tick_each_entity` registrar flags, and family batching) and carries one entity (`entity`, `kind`). Version 5 adds the server's frames, paintings, armor stands and thrown tridents.
 */
@SideAnnotation(Side.BOTH)
public interface EntityTickPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityTickPost(java.lang.String dimension, java.lang.Integer entity, java.lang.String kind, CallbackInfo ci);
}