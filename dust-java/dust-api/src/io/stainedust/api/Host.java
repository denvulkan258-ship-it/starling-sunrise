package io.stainedust.api;

/**
 * Native bridge implemented by Rust (DustBrige.so) via JNI RegisterNatives.
 */
public final class Host {
    private Host() {}

    public static native void sendMessage(String message);
    public static native double getPlayerX();
    public static native double getPlayerY();
    public static native double getPlayerZ();
    public static native int getPlayerHealth();
    public static native long getTickCount();
    public static native String getPlayerName();
}
