package io.stainedust.api;

@FunctionalInterface
public interface HookListener {
    void onHook(Object... args);
}
