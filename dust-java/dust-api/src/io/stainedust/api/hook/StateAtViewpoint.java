package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The block state the camera at `viewpoint` sees of the block `state` at `pos` (`IBlockExtension.getStateAtViewpoint`), so a partial fluid block, a tank or a waterlogged mod block can show underwater fog only while the eye is really inside the liquid. `seen` starts at `state`: set it to the state whose fluid and powder snow the camera should read. Asked as the client finds the fluid at the camera (`Camera.getFluidInCamera`) for the block at the eye, the block above it and the blocks at the near plane's centre and corners: the fog, the field of view in a fluid, the water vision, the sky's dark disc and conduit power's underwater vision read it. The first-person water overlay uses the player's tick-sampled eye fluid instead; change its eligibility with `camera_submersion`. The client host is read-only; answer from the event alone, as the game asks every frame. With no part on any block the subscription check skips the asks; otherwise each block read costs one table lookup. Diverges from upstream: new hook.
 */
public final class StateAtViewpoint {
    public static final String ID = "state_at_viewpoint";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:StateAtViewpointEvent";

    private StateAtViewpoint() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
