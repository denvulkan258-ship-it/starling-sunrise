package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ServerChatEvent`: a player's chat message, through their chain, is about to be broadcast. `player_id` is the server's entity id for the player, `player` their UUID, `username` their name and `raw_text` what they typed. `message` starts as that text; replace it and players see the new message (`withUnsignedContent`: a signed message keeps its signature), and the log shows it. Set `cancel` and nobody sees it, and it doesn't count toward the chat spam limit. Commands (`/say`, `/msg`...) are not chat here. Server-side, with no player's state swapped in. A component deeper than 512 nodes refuses capture or the whole writeback; no event field is applied if any Text field fails conversion.
 */
public final class ServerChat {
    public static final String ID = "server_chat";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ServerChatEvent";

    private ServerChat() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
