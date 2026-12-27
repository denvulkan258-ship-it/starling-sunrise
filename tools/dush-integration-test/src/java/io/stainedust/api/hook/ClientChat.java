package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ClientChatEvent`: the play listener is about to send a chat message, from the chat box or `NetworkClientHost::send_chat`. Edits are applied before signing. Return `Flow::Cancel` or clear `message` to send nothing. `original_message` stays unchanged. Does not run for commands. A message a listener sends with `send_chat` is submitted on the next event-loop wave, so it reaches this hook after the running one returns; use `message` to replace the running one.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientChat {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void clientChat(java.lang.Integer playerid, java.math.BigInteger playeruuid, java.lang.String originalmessage, java.lang.String message, java.lang.Boolean cancel, CallbackInfo ci);
}