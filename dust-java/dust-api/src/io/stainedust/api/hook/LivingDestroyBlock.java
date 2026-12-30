package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A mob is about to destroy a block (NeoForge's `LivingDestroyBlockEvent`): a wither breaking blocks around it, a ravager breaking leaves, the ender dragon's wall check, an enderman picking a block up, a silverfish waking its friends (the infested blocks break), a zombie breaking a door or a turtle egg. `entity` is its entity id, `kind` its type (`minecraft:wither`), `pos` the block and `state` its state. Canceling keeps the block (an enderman then holds nothing). Asked once per block, only while a mod is loaded. Server-side.
 */
public final class LivingDestroyBlock {
    public static final String ID = "living_destroy_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingDestroyBlockEvent";

    private LivingDestroyBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
