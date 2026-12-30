package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player shearing a mob is about to do so. Set `cancel` to leave the mob and shears unchanged. The guest's state is swapped in. The listener may change the world: straight after it returns without cancelling, the game finds the mob again by its entity id and checks that it still exists, is not removed, and that the held stack keeps its item and count; if not, the click is spent and nothing is sheared.
 */
public final class PlayerShearEntity {
    public static final String ID = "player_shear_entity";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerShearEntityEvent";

    private PlayerShearEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
