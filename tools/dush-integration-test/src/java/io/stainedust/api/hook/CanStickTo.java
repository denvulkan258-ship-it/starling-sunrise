package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the block state this part is attached to sticks to `other`, the state beside it (`IBlockExtension.canStickTo`): set `sticks` to decide. `sticks` starts with vanilla's answer: false for honey beside slime (as `is_slime_block` tells slime), otherwise true when either state is sticky (`is_sticky_block`). Two blocks stick when each says it sticks to the other, as `PistonStructureResolver` asks (NeoForge's `canStickToEachOther`), so a part that answers false for one neighbour is enough to let go of it and a part cannot make a block stick to one that refuses. The pair is asked from both sides, and the other block's part, if it has one, answers its own side. Asked on an authoritative server while a piston resolves its structure: answer from the two states, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface CanStickTo {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void canStickTo(java.lang.Object dimension, java.lang.Object state, java.lang.Object other, java.lang.Boolean sticks, CallbackInfo ci);
}