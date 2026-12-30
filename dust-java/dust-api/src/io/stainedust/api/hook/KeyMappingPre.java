package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A physical key or mouse button bound to the gameplay mapping `mapping` (`key.jump`, `key.attack`...) changes state while playing, before the game acts on it. `pressed` is true for a press (a key's repeat counts as one, as the game takes it) and false for a release. Cancel a press to drop it for every mapping bound to its input: the game holds nothing and acts on nothing. A release cannot be canceled, so what the game holds is always let go. Told for the keys and mouse buttons the window takes (agent control's included), after the window's own shortcuts (fullscreen, screenshot, debug keys), and only with no screen open; not for a controller, whose presses go straight to the mappings, nor for a mod's [`crate::VanillaKeyMappingRef::set_down`] or [`crate::VanillaKeyMappingRef::click`], which do not change physical input. No NeoForge counterpart. Client-side.
 */
public final class KeyMappingPre {
    public static final String ID = "key_mapping_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:KeyMappingPreEvent";

    private KeyMappingPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
