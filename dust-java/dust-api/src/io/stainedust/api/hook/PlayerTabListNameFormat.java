package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * ServerPlayer.getTabListDisplayName: the name the Tab list shows for `player`, None to let the client choose it. Replace `display_name` to change it. It runs while the Tab list is built. Answer from the arguments and `context` alone, and fast: `context` holds the side, the registries and the settings of the resource generation, and a `/reload` builds the next one. A name the API can't carry skips the listeners for that call; a `display_name` the engine can't take back is dropped, and the name stays as it was.
 */
public final class PlayerTabListNameFormat {
    public static final String ID = "player_tab_list_name_format";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerTabListNameFormatEvent";

    private PlayerTabListNameFormat() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
