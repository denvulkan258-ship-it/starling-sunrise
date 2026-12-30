package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A grindstone at `pos` made its result after its inputs changed, for the server player `player` (UUID) and `player_entity_id` (`GrindstoneEvent.OnPlaceItem`, matching NeoForge `CommonHooks.onGrindstoneChange` in `GrindstoneMenu.createResult`), including the three input notifications of an accepted take: `inputs` lends the input stacks and vanilla result. Runs inline without a decided-action transaction or rollback on cancel. Cancellation is checked before converting `edits.output` and clears slot 2 without rolling back listener writes. Otherwise leave `edits.output` at `None` to keep vanilla's result and experience, or set a replacement stack and its `edits.xp` (any negative value falls through to vanilla's experience roll; nonnegative values set the award). An invalid replacement stack is logged and ignored, keeping vanilla's result. A panicking listener is caught and leaves vanilla's result. Server-side.
 */
public final class GrindstonePlace {
    public static final String ID = "grindstone_place";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:GrindstonePlaceEvent";

    private GrindstonePlace() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
