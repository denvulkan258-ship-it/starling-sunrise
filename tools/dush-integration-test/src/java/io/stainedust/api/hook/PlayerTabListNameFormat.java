package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * ServerPlayer.getTabListDisplayName: the name the Tab list shows for `player`, None to let the client choose it. Replace `display_name` to change it. It runs while the Tab list is built. Answer from the arguments and `context` alone, and fast: `context` holds the side, the registries and the settings of the resource generation, and a `/reload` builds the next one. A name the API can't carry skips the listeners for that call; a `display_name` the engine can't take back is dropped, and the name stays as it was.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerTabListNameFormat {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void playerTabListNameFormat(java.math.BigInteger player, java.lang.String name, java.util.Optional<java.lang.Object> displayname, CallbackInfo ci);
}