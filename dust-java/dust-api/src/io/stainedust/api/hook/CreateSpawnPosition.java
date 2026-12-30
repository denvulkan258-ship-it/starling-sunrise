package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a new server level selects its initial world spawn (NeoForge's `LevelEvent.CreateSpawnPosition`), after the Overworld's `level_load` and before the remaining configured levels are opened. The vanilla Debug preset uses its fixed spawn and skips this hook.
 */
public final class CreateSpawnPosition {
    public static final String ID = "create_spawn_position";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CreateSpawnPositionEvent";

    private CreateSpawnPosition() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
