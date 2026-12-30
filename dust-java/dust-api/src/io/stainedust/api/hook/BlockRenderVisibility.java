package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Hides a block state from the mesher: set `event.hidden` and the state draws nothing, as if its blocks were air. Its neighbours' faces toward it show, it no longer hides what is behind it, and its fluid layer and block entity are not drawn; light, collision and the server are untouched. The answer depends on the state alone and is resolved at mesh time, never per frame: the game asks once for every state when the client joins a world, and again for every state each time a mod calls `ClientHost::refresh_render_visibility` (a toggle, an ore scanner). Attach the part to vanilla blocks with `block_part_tag`. With no mod answering, the mesher pays nothing.
 */
public final class BlockRenderVisibility {
    public static final String ID = "block_render_visibility";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private BlockRenderVisibility() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
