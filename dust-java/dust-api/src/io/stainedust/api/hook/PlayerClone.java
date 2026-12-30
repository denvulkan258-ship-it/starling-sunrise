package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player's data was copied to their new player (NeoForge's `PlayerEvent.Clone`, from `ServerPlayer.restoreFrom`): `was_death` is true after a death, false when they left the End after the credits (`respawn` with `keepAllPlayerData`). `original` is a direct, callback-scoped loan ([`OriginalPlayer`]) of the retained original player, enforced at compile time so it cannot outlive the hook. It supports attachment reads on the old player without default insertion. Saved values decode once, and cache writes, explicit writes and removals are journaled to `host.transaction` without touching the replacement. It also provides `with_inventory` over the 43-slot vanilla inventory, `persistent_data`, health, experience, active effects, position, source dimension and source level. `player` is the replacement's UUID, already assigned its final level, including any `player_respawn_position` redirect. Heard after removal of the old player's menus and after the data copy, before placement or bulk attachment publication. On both routes an installed descriptor must have a persistence codec to copy; on death it must also opt in. Saved data for absent packages remains opaque and uses its stored flag on death. Old bulk tokens are stale. Not cancellable.
 */
public final class PlayerClone {
    public static final String ID = "player_clone";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerCloneEvent";

    private PlayerClone() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
