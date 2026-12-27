package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A minecart passed over a rail block state this part is attached to (the moment `AbstractMinecart` calls `activateMinecart` on an activator rail, for every rail; Forge's `IBaseRailExtension.onMinecartPass`, which NeoForge 26.3 no longer has, so this hook has no counterpart). `event.entity` is the cart, `event.pos` the rail. With the old minecart physics it fires once per tick the cart is on a rail; with `minecart_improvements` once per track iteration, so a fast cart can pass several times in a tick. It fires after the cart's batch has ticked, not mid-move, so a write the part makes (a velocity change through the cart handle) lands on the stored cart, and a pass whose cart is gone or whose rail changed is dropped. Only a rail state a part listens for is recorded; with no such part nothing is kept. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface MinecartPass {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void minecartPass(java.lang.Object state, java.lang.Object pos, java.lang.Object entity, CallbackInfo ci);
}