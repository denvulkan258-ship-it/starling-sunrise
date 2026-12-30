package io.stainedust.api;

public interface HookListener {
    void onHook(String hookName, Object... args);
}
