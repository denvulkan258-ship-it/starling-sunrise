package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, whether the block `state` at `pos`, under a fire, keeps that fire burning (`FireBlock.tick`'s check of the dimension's `infiniburn` tag), asked on every tick of the fire above it: `Some(true)` makes the fire endless, as netherrack does in the overworld (rain doesn't put it out and it never burns out), and `Some(false)` refuses a block the tag lists. Left `None`, the dimension's tag answers. Asked only for the block under a fire, so its side is always the top. Answer only for your own blocks. The level is read-only.
 */
public final class IsFireSource {
    public static final String ID = "is_fire_source";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private IsFireSource() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
