package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A client's random display tick of the block `state` at `pos` (`Block.animateTick`): `ClientLevel.animateTick` picked `pos` among the 667 random positions within 16 and the 667 within 32 blocks of the player it samples each client tick. Add particles with `host.add_particle` and play sounds with `host.play_local_sound`: a torch's smoke, a furnace's flames, redstone ore's dust. `level` is the client's level, `random` its random (`ClientLevel.random`, the one vanilla lends `animateTick`), so a port keeps Java's odds: `random.next_float() < 0.04` as `random.nextFloat() < 0.04f`. Only parts on the picked state's block are called, inside the pick: after the block's own vanilla effects, before its fluid's and the next pick. A block with no part answering costs the sampler one table lookup. Never called on a server, nor for a screen's scene. A resource pack's Polytone `disable_particles` on the block stops the part's call too, as it stops the block's own.
 */
public final class AnimateTick {
    public static final String ID = "animate_tick";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:AnimateTickEvent";

    private AnimateTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
