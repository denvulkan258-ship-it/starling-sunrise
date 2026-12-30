package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether what `player` wears on their head disguises their gaze from `observer` (NeoForge's `IItemExtension.isGazeDisguise`, vanilla's `LivingEntity.PLAYER_NOT_WEARING_DISGUISE_ITEM`). `disguised` comes in as vanilla's answer: true when the head item is in `#minecraft:gaze_disguise_equipment`, as a carved pumpkin is. Set it true and the gaze doesn't count; set it false and it counts even under a carved pumpkin. Asked by an enderman each time its goals check a stare (`Enderman.isBeingStaredBy`, before the look is measured and before `enderman_anger`), and by an awake creaking each time it checks whether it is looked at (`Creaking.checkCanMove`; a dormant creaking wakes whatever the player wears, so it doesn't ask). Read the worn stack with `host.living(player.entity())` and `with_equipment`. Server-side: the mob AI asks through `MobWorld::mob_hooks`, set only on an authoritative server while a mod listens, so with no listener the check is the tag test alone.
 */
public final class GazeDisguise {
    public static final String ID = "gaze_disguise";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private GazeDisguise() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
