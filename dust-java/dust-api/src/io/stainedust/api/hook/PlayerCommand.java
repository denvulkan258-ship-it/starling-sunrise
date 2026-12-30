package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A command a player typed (NeoForge's `CommandEvent`, before `Commands.performCommand` runs it), without its slash: any command, vanilla's and the mods' own, also one the player may not run. Set `canceled` to stop it: nothing runs and nothing is answered but the lines pushed to `replies`, which go to the player as system chat. No player's state is swapped in and the server's player list is busy with this one, so `PlayerRef::tell` and the other player helpers reach nobody here: answer through `replies`. Once for each command a player sends, on a server, and for each line of a quiet command batch (`sunrise:quiet_commands`, whose replies are dropped). A command the server refuses before reading it (unsigned chat arguments, the chat rate limit) never reaches it.
 */
public final class PlayerCommand {
    public static final String ID = "player_command";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerCommand() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
