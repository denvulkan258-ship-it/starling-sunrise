package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player was loaded from the world's save (NeoForge's `PlayerEvent.LoadFromFile`, `PlayerList.loadPlayerData`): their `.dat` has been read and applied, and they are not placed in a level yet. `directory` is the world's player directory (`players/data`): a mod reads its own file there, named `<uuid>.<suffix>` as `getPlayerFile(suffix)` names it. Heard once for each join, for the owner of an integrated server as for anyone else, on a server, with no player's state swapped in. Not cancellable.
 */
public final class PlayerLoadFromFile {
    public static final String ID = "player_load_from_file";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerLoadFromFileEvent";

    private PlayerLoadFromFile() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
