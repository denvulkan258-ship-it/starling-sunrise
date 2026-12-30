package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `PlayerFlyableFallEvent`: server player `player` (`name`) landed after falling `distance` blocks at damage multiplier `multiplier` while allowed to fly (a creative or spectator player walking), so `Player.causeFallDamage` returned early and nothing was hurt. Listen only. Once for each landing, after the fall's block reaction. The player's state is swapped in. Server-side.
 */
public final class PlayerFlyableFall {
    public static final String ID = "player_flyable_fall";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerFlyableFallEvent";

    private PlayerFlyableFall() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
