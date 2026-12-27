package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A screen initialized or rebuilt its children (`ScreenEvent.Init.Post`, vanilla's `Screen.init` / `Screen.rebuildWidgets`), after `screen_init_pre`. Use `event.widgets` to inspect, mutate, hide, disable, move, remove, or mount buttons, text fields, and custom widgets on every engine-drawn and mod screen. A layout-only `repositionElements` resize clears bounds overrides on the screen's own widgets while keeping other overrides and mounted widgets and does not fire this hook; other resizes and sub-page switches rebuild and fire `screen_init_pre` then `screen_init_post`. A new chat instance initializes once even when it replaces one with the same ID and rectangle. A vetoed opening does not initialize a screen. A panicking listener publishes no edits. Vanilla Options subscreens report their own `ScreenView.id` (`video_settings`, `sound_options`, `controls`, etc.).
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenInitPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void screenInitPost(java.lang.Object screen, java.lang.Object widgets, CallbackInfo ci);
}