package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Say which fluid, and how much, one of your cauldron blocks holds (NeoForge `RegisterCauldronFluidContentEvent`), so the fluid capability (`FLUIDS`) fills and drains it as it does vanilla's water and lava cauldrons. Asked once the block registry is resolved, before any world opens, and again on a resource reload. Give `event.contents.register(block, fluid, total, level)` the block and fluid keys your `register` hook requested, the millibuckets the cauldron holds when full, and the name of its integer level property, or none for a cauldron only ever full. The engine refuses, with one logged warning naming both sides, a block that already has a content, a fluid that already has a cauldron, an unknown block or fluid, a level property the block lacks or that isn't an integer, and a total of 0 or one that doesn't divide evenly by the levels; the rest of a mod's contents still apply. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
public final class RegisterCauldronFluidContent {
    public static final String ID = "register_cauldron_fluid_content";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterCauldronFluidContentEvent";

    private RegisterCauldronFluidContent() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
