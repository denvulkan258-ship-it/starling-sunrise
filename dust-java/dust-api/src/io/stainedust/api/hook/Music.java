package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Choose this client's music, once a client tick: `music` and `volume` hold what vanilla chose (`Minecraft.getSituationalMusic` and `getMusicVolume`: the biome's track, the creative or underwater one, a boss's, the menu's; None for silence). Set `music` to a track of your own, a sound event of your content mod's `sounds.json` such as `Music::new("mymod:music.spring", 1200, 6000, false)` (the delays in ticks between songs, and whether it cuts off a different song playing), None to keep vanilla's quiet, or change `volume` (0 to 1) to fade it.
 */
public final class Music {
    public static final String ID = "music";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MusicEvent";

    private Music() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
