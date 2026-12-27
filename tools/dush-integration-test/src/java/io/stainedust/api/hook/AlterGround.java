package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A tree's `alter_ground` decorator (`AlterGroundDecorator.place`, the podzol under a big spruce) is about to turn the ground around `positions`: the lowest of its trunk or roots (`logs` if it has no roots, `logs` and `roots` when they start level, else `roots`); only those at the first one's Y are placed around. `logs`, `leaves` and `roots` are the decorator context's lists, each sorted by Y. Set `provider` to your own `GroundProvider::Mod` to choose a canonical `BlockState` for the ground; to change it only where you like, wrap the provider you found and ask it for the rest, since several mods may each wrap the one before. Once per decorated tree, before any ground is placed; the hook itself draws nothing. Server-side, on the worldgen worker threads (and on the server thread when a sapling grows), with the server's worldgen `context`: no `Host`, no writes.
 */
@SideAnnotation(Side.SERVER)
public interface AlterGround {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void alterGround(java.lang.Object logs, java.lang.Object leaves, java.lang.Object roots, java.lang.Object positions, java.lang.Object provider, CallbackInfo ci);
}