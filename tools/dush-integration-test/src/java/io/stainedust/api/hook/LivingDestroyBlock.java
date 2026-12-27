package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob is about to destroy a block (NeoForge's `LivingDestroyBlockEvent`): a wither breaking blocks around it, a ravager breaking leaves, the ender dragon's wall check, an enderman picking a block up, a silverfish waking its friends (the infested blocks break), a zombie breaking a door or a turtle egg. `entity` is its entity id, `kind` its type (`minecraft:wither`), `pos` the block and `state` its state. Canceling keeps the block (an enderman then holds nothing). Asked once per block, only while a mod is loaded. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface LivingDestroyBlock {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingDestroyBlock(java.lang.Integer entity, java.lang.String kind, java.lang.Object pos, java.lang.Object state, java.lang.Boolean cancel, CallbackInfo ci);
}