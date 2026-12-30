package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ClientChatEvent`: the play listener is about to send a chat message, from the chat box or `NetworkClientHost::send_chat`. Edits are applied before signing. Return `Flow::Cancel` or clear `message` to send nothing. `original_message` stays unchanged. Does not run for commands. A message a listener sends with `send_chat` is submitted on the next event-loop wave, so it reaches this hook after the running one returns; use `message` to replace the running one.
 */
public final class ClientChat {
    public static final String ID = "client_chat";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientChatEvent";

    private ClientChat() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
