package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's fishing rod, with `state`: 0 the cast (`FishingRodItem.use` throwing the bobber), 1 a fish biting (`FishingHook.catchingFish`), 2 the reel-in of a bite, which gives the catch, 3 the reel-in with nothing on the line, 4 the reel-in of a bobber hooked to an entity or item (like Bukkit's `PlayerFishEvent`; NeoForge's `ItemFishedEvent` is later, in `FishingHook.retrieve`). Set `cancel` on the cast and nothing is thrown; on a bite the fish gets away and the wait starts over; on a reel-in (2 to 4) nothing happens, the bobber stays out and the rod takes no wear. The bobber ending by itself (too far, the rod put away, the owner dying), nor the host of a LAN world's rod. The player's state is swapped in, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Once for each cast, bite and reel-in, on a server.
 */
public final class PlayerFish {
    public static final String ID = "player_fish";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerFishEvent";

    private PlayerFish() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
