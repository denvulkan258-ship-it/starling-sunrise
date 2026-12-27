package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A command a player typed (NeoForge's `CommandEvent`, before `Commands.performCommand` runs it), without its slash: any command, vanilla's and the mods' own, also one the player may not run. Set `canceled` to stop it: nothing runs and nothing is answered but the lines pushed to `replies`, which go to the player as system chat. No player's state is swapped in and the server's player list is busy with this one, so `PlayerRef::tell` and the other player helpers reach nobody here: answer through `replies`. Once for each command a player sends, on a server, and for each line of a quiet command batch (`sunrise:quiet_commands`, whose replies are dropped). A command the server refuses before reading it (unsigned chat arguments, the chat rate limit) never reaches it.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerCommand {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerCommand(java.math.BigInteger player, java.lang.String name, java.lang.String command, java.lang.Boolean canceled, java.util.List<java.lang.Object> replies, CallbackInfo ci);
}