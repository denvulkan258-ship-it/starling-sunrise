package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Edit the stock hotbar's attack indicator for this draw only (`Hud.extractItemHotbar`). After item extraction, `event.progress` starts at the local player's attack strength at partial tick zero, even if the camera follows another player. This runs at full charge too: `1.0` hides the indicator, while a lower value makes it visible. Each listener receives the last accepted value. Progress must be finite and in `0.0..=1.0` (`Player.getAttackStrengthScale`); a refused write leaves the accepted value in place without disabling the listener. This hook cannot cancel the layer or change the crosshair indicator, attack charge or combat. Runs with a read-only client Host, only in Hotbar mode with a visible HUD and a player camera, outside spectator mode. It does not run if the original hotbar body is cancelled, replaced or skipped by a wrapper.
 */
public final class HotbarAttackIndicatorProgress {
    public static final String ID = "hotbar_attack_indicator_progress";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private HotbarAttackIndicatorProgress() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
