package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ClientPlayerChangeGameTypeEvent`: observe any `PlayerInfo` game type change before the new mode is stored and after `LocalPlayer.onGameModeChanged` runs. `player_id` is `Some` when the profile has a player entity in the client level.
 */
public final class ClientPlayerChangeGameType {
    public static final String ID = "client_player_change_game_type";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ClientPlayerChangeGameType() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
