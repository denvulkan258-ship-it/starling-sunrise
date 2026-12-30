package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A write through `Level.setBlock` held and the block at `pos` changed from `old` to `new` (`IBlockExtension.onBlockStateChange`), heard at the end of the write, where vanilla runs `updatePOIOnBlockStateChange`: after the block-entity removal, `on_place`, the client update, the neighbour updates and the neighbours' shape updates. The parts of `old`'s block hear it, then, when the block changed, the parts of `new`'s block; `state` is the state whose block's parts are asked. A write that `on_place` replaced with another block is not heard; the write that replaced it is. Heard on both sides: a server's writes, a client's replay of a piston's move and the blocks a client takes from the server (`LevelSide` names which). Applied local predictions are heard at once with `predicted: true`; server writes, settled corrections and all server-side writes have `predicted: false`. A held server update is unheard until acknowledgement; a confirmed prediction is not heard twice, and a denial hears predicted-to-server once. Equal-state writes and unapplied guesses are not heard. The level is read-only. A panicking part is contained. With no listener, one flag check builds nothing. Diverges from upstream: new hook.
 */
public final class OnBlockStateChange {
    public static final String ID = "on_block_state_change";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private OnBlockStateChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
