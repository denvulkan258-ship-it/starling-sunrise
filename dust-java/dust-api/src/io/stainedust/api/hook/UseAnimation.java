package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Item.getUseAnimation` of `stack`: the animation the renderer draws while the stack is in use, which `ItemStack::use_animation` also reads. `animation` arrives with the item's vanilla answer; the item's Part may change it. A `Spear` override on an item without kinetic data is refused as `None`. Asked on the client when each render consumer updates, and on either side when a mod reads `ItemStack::use_animation`, with `host` read-only: answer from the stack alone, the same on both sides. From inside this callback, a read of `ItemStack::use_animation` for any stack of the same item (a copy with another count or components included) does not ask its Part again: it gets the item's own answer. Another item's read asks that item's Parts. Contract version 3: version 2 asked no Part again for any read from inside the callback; version 1 was asked on the client only, with a `ClientHost`.
 */
public final class UseAnimation {
    public static final String ID = "use_animation";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:UseAnimationEvent";

    private UseAnimation() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
