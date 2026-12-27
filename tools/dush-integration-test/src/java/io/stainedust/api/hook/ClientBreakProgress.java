package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The client level of `dimension` was told that `breaker` (an entity id) cracked the block at `pos` to `progress` (vanilla's `ClientLevel.destroyBlockProgress`): 0 to 9 shows that crack stage, any other value takes the breaker's crack away. Told on both routes the game tells the client level by: the server's block destruction packet, and the local player's own dig (its stage when it starts and on every tick after, -1 when it stops or the block breaks). A repeated stage is told again, as vanilla tells its level every tick of a dig. A mod's own `set_client_break_progress` is not told, so a listener may call it. Only on a client of a server, single player's window included. Client-side; with no listener a crack costs one flag check. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientBreakProgress {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientBreakProgress(java.lang.String dimension, java.lang.Integer breaker, java.lang.Object pos, java.lang.Integer progress, CallbackInfo ci);
}