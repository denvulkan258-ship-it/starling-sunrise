package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The End's dragon fight is about to tick (`EnderDragonFight.tick`, which `ServerLevel.tick` runs before the level's entities), on the server, on every running tick while the End's `ServerLevel.emptyTime` is under 300: from the level's opening and up to 300 ticks after it last held a player's or a forced ticket, with the End in place. In an End with no such ticket only the fight's player scan follows. `level` is the End. Set `canceled` and the fight does nothing this tick: no player scan for its boss bar, no arena ticket, no state scan, no respawn stage, no dragon found or made, no crystal count. A mod that runs a fight of its own does it here, with `LevelRef::dragon_fight_try_respawn`, `LevelRef::dragon_fight_reset_spike_crystals` and the dragon's own handle. The dragon and the crystals still tick as entities, and the pillars' crystals are still placed once with the arena, as world generation places them in vanilla. NeoForge has no such event.
 */
public final class DragonFightTick {
    public static final String ID = "dragon_fight_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private DragonFightTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
