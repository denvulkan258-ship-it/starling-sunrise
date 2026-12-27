package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player was loaded from the world's save (NeoForge's `PlayerEvent.LoadFromFile`, `PlayerList.loadPlayerData`): their `.dat` has been read and applied, and they are not placed in a level yet. `directory` is the world's player directory (`players/data`): a mod reads its own file there, named `<uuid>.<suffix>` as `getPlayerFile(suffix)` names it. Heard once for each join, for the owner of an integrated server as for anyone else, on a server, with no player's state swapped in. Not cancellable.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerLoadFromFile {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerLoadFromFile(java.math.BigInteger player, java.lang.String name, java.lang.Object directory, CallbackInfo ci);
}