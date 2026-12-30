package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An item frame (`minecraft:item_frame`, `minecraft:glow_item_frame`) or a painting (`minecraft:painting`), `kind` its entity type and `pos` the block it hangs in, is about to break: a server player's hit (`player`, their state swapped in, so `PlayerRef::tell` answers them), a blast, or the wall it hangs on gone (`player` None for both). Where `BlockAttachedEntity.hurtServer` and its survival check would kill it, before anything drops or sounds. Set `cancel` and it stays, as it was. A hit that only takes the item out of a frame does not break the frame and is not asked. The game's own player's hit is not asked, nor is `/kill`. The listener may change the world: straight after it returns without cancelling, the game finds the frame or painting again by its entity id; if it is gone, or an empty frame being broken now holds an item, nothing breaks and nothing is removed.
 */
public final class HangingBreak {
    public static final String ID = "hanging_break";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:HangingBreakEvent";

    private HangingBreak() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
