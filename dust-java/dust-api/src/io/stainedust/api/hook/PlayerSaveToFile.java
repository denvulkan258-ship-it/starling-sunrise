package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player was saved to the world's store (NeoForge's `PlayerEvent.SaveToFile`, `PlayerList.save`): when they leave or the world closes, when a dedicated or integrated server saves its guests, and for an integrated server's owner when the world saves them. Fires only after successful replacement of the player file, independently of world metadata. `directory` is the world's player directory (`players/data`): write your own file there, named `<uuid>.<suffix>`, never the player's `.dat`. The player may be leaving, so no player's state is swapped in. Not cancellable. On a full world save, including an autosave, successful player writes and these notifications finish before the first `level_save`; placed players stay online. A world save before any player joins has no player to save.
 */
public final class PlayerSaveToFile {
    public static final String ID = "player_save_to_file";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerSaveToFileEvent";

    private PlayerSaveToFile() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
