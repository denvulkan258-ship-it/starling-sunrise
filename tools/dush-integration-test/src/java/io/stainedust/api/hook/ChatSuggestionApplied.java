package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `chat_suggestion_applied(original, start, end, suggestion, input)` reports a chat completion after Tab or a click. The range is in UTF-16 units of the list's original input, including when cycling; input is the resulting length-limited field value. Client-only, read-only. Bundles need "hooks": @API:chat_suggestion_applied@.
 */
@SideAnnotation(Side.CLIENT)
public interface ChatSuggestionApplied {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chatSuggestionApplied(java.lang.String original, java.lang.Object start, java.lang.Object end, java.lang.String suggestion, java.lang.String input, CallbackInfo ci);
}