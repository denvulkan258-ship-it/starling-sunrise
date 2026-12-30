package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A key event after handling, the window's or the control socket's `key` (one press, then one release for a tap), including repeats and consumed shortcuts (`InputEvent.Key`). `key` is vanilla's name for the physical key (`key.keyboard.a`, `key.keyboard.unknown` for one it doesn't name; `getKey`), `layout_key` its name for the key the keyboard layout produced (`getKeycode`: AZERTY's key at QWERTY's W gives `key.keyboard.z`; a named key such as Enter keeps the physical name; `None` for a character other than one ASCII letter or digit, a dead key's accent included since it arrives as its character, and for a key vanilla doesn't name) and `raw_code` a code telling physical keys apart, named or not (`getScanCode`: the platform scan code, stable within a platform only). `action` is what it did, and the modifier bits the screen hooks' GLFW encoding. Not cancellable.
 */
public final class InputKey {
    public static final String ID = "input_key";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:InputKeyEvent";

    private InputKey() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
