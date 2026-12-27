package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ServerChatEvent`: a player's chat message, through their chain, is about to be broadcast. `player_id` is the server's entity id for the player, `player` their UUID, `username` their name and `raw_text` what they typed. `message` starts as that text; replace it and players see the new message (`withUnsignedContent`: a signed message keeps its signature), and the log shows it. Set `cancel` and nobody sees it, and it doesn't count toward the chat spam limit. Commands (`/say`, `/msg`...) are not chat here. Server-side, with no player's state swapped in. A component deeper than 512 nodes refuses capture or the whole writeback; no event field is applied if any Text field fails conversion.
 */
@SideAnnotation(Side.SERVER)
public interface ServerChat {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void serverChat(java.lang.Integer playerid, java.math.BigInteger player, java.lang.String username, java.lang.String rawtext, java.lang.Object message, java.util.List<java.lang.Object> replies, java.lang.Boolean cancel, CallbackInfo ci);
}