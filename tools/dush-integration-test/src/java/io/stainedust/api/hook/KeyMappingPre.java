package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A physical key or mouse button bound to the gameplay mapping `mapping` (`key.jump`, `key.attack`...) changes state while playing, before the game acts on it. `pressed` is true for a press (a key's repeat counts as one, as the game takes it) and false for a release. Cancel a press to drop it for every mapping bound to its input: the game holds nothing and acts on nothing. A release cannot be canceled, so what the game holds is always let go. Told for the keys and mouse buttons the window takes (agent control's included), after the window's own shortcuts (fullscreen, screenshot, debug keys), and only with no screen open; not for a controller, whose presses go straight to the mappings, nor for a mod's [`crate::VanillaKeyMappingRef::set_down`] or [`crate::VanillaKeyMappingRef::click`], which do not change physical input. No NeoForge counterpart. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface KeyMappingPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void keyMappingPre(java.lang.String mapping, java.lang.Boolean pressed, java.lang.Boolean canceled, CallbackInfo ci);
}