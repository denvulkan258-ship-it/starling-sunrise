package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The client level of `dimension` was told that `breaker` (an entity id) cracked the block at `pos` to `progress` (vanilla's `ClientLevel.destroyBlockProgress`): 0 to 9 shows that crack stage, any other value takes the breaker's crack away. Told on both routes the game tells the client level by: the server's block destruction packet, and the local player's own dig (its stage when it starts and on every tick after, -1 when it stops or the block breaks). A repeated stage is told again, as vanilla tells its level every tick of a dig. A mod's own `set_client_break_progress` is not told, so a listener may call it. Only on a client of a server, single player's window included. Client-side; with no listener a crack costs one flag check. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
public final class ClientBreakProgress {
    public static final String ID = "client_break_progress";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientBreakProgressEvent";

    private ClientBreakProgress() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
