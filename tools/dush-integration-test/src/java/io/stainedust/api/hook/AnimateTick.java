package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A client's random display tick of the block `state` at `pos` (`Block.animateTick`): `ClientLevel.animateTick` picked `pos` among the 667 random positions within 16 and the 667 within 32 blocks of the player it samples each client tick. Add particles with `host.add_particle` and play sounds with `host.play_local_sound`: a torch's smoke, a furnace's flames, redstone ore's dust. `level` is the client's level, `random` its random (`ClientLevel.random`, the one vanilla lends `animateTick`), so a port keeps Java's odds: `random.next_float() < 0.04` as `random.nextFloat() < 0.04f`. Only parts on the picked state's block are called, inside the pick: after the block's own vanilla effects, before its fluid's and the next pick. A block with no part answering costs the sampler one table lookup. Never called on a server, nor for a screen's scene. A resource pack's Polytone `disable_particles` on the block stops the part's call too, as it stops the block's own.
 */
@SideAnnotation(Side.CLIENT)
public interface AnimateTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void animateTick(java.lang.Object level, java.lang.Object pos, java.lang.Object state, java.lang.Object random, CallbackInfo ci);
}