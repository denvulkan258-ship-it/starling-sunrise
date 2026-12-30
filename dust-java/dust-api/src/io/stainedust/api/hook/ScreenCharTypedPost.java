package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A typed character that neither the receiving screen nor its mounted widgets took (`ScreenEvent.CharacterTyped.Post`, vanilla's `Screen.charTyped` returning false), once per printable character that `screen_char_typed_pre` let through: `c` and `modifiers` as there. Not cancellable (matching NeoForge's `ScreenEvent.CharacterTyped.Post`, which is an unhandled post-dispatch notice). Window characters (including IME commits and text without a physical key) and the control socket's `type` fire it on the receiving screen when the matching Pre did not cancel. A held edit modifier makes a physical key a shortcut instead of text; a controller's keyboard does not synthesize this hook.
 */
public final class ScreenCharTypedPost {
    public static final String ID = "screen_char_typed_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenCharTypedPostEvent";

    private ScreenCharTypedPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
