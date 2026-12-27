package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player took an anvil's result at `pos` (`AnvilCraftEvent.Pre`, matching NeoForge `AnvilMenu.onTake`), before the levels are charged, the inputs used up and the anvil worn. `inputs` borrows the input stacks, result and level cost (`xp_cost`) from before the take. Set `cancel` to return early before charging levels, consuming inputs, damaging the anvil or firing `anvil_craft_post`, without undoing the click's item move (the listener handles any post-processing itself).
 */
@SideAnnotation(Side.SERVER)
public interface AnvilCraftPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void anvilCraftPre(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Object inputs, java.lang.Boolean cancel, CallbackInfo ci);
}