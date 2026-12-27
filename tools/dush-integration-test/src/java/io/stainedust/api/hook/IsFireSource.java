package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, whether the block `state` at `pos`, under a fire, keeps that fire burning (`FireBlock.tick`'s check of the dimension's `infiniburn` tag), asked on every tick of the fire above it: `Some(true)` makes the fire endless, as netherrack does in the overworld (rain doesn't put it out and it never burns out), and `Some(false)` refuses a block the tag lists. Left `None`, the dimension's tag answers. Asked only for the block under a fire, so its side is always the top. Answer only for your own blocks. The level is read-only.
 */
@SideAnnotation(Side.SERVER)
public interface IsFireSource {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void isFireSource(java.lang.Object dimension, java.lang.Object state, java.lang.Object pos, java.util.Optional<java.lang.Boolean> source, CallbackInfo ci);
}