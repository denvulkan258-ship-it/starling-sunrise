package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player took an anvil's result at `pos` and the levels, inputs and anvil wear are done (`AnvilCraftEvent.Post`); a broken anvil is already air. `inputs` borrows the same pre-take input stacks, result and level cost as `anvil_craft_pre`. Not called when `anvil_craft_pre` cancelled.
 */
@SideAnnotation(Side.SERVER)
public interface AnvilCraftPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void anvilCraftPost(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Object inputs, CallbackInfo ci);
}