package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `DispenserBlock.getDispenseMethod`, before the item's `dispense_item`: the block the dispenser faces chooses what the dispense does, for any item, including vanilla items, on the authoritative server (not droppers). `state` is the block at `pos` moved by `facing` (air included), and the part is asked only for that block. An answer wins: no item part is asked and vanilla's behaviour doesn't run. The answer is `dispense_item`'s: a remainder of None empties the slot, `Some(stack)` replaces it (the hook owns consumption: no extra item is removed afterwards), and `event` is the level event played with the smoke: 1000 the click, 1001 the fail sound, or 0 for no sound or smoke. Leave answer None and `dispense_item` decides. In an open transaction in the dispenser's level, sound and smoke follow the behaviour's published effects at the outermost commit and are discarded on abort. The remainder is detached until the dispenser writes its slot. An invalid remainder is reported without writing or notifying the slot, and no other behaviour runs. A disabled owner's subscribed method skips the slot write and dispense events unless an earlier enabled Part supplies a reply the engine accepts.
 */
public final class DispenseMethod {
    public static final String ID = "dispense_method";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:DispenseMethodEvent";

    private DispenseMethod() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
