package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The player `tamer` (UUID) and `tamer_entity_id` is about to tame the mob `entity` of `kind` (`AnimalTameEvent`): its taming roll succeeded (a wolf's bone, a cat's fish, a parrot's seeds or a nautilus's food; a horse, donkey, mule or llama the player rides). Set `cancel` for the attempt to fail instead, as a failed roll does: smoke for a pet, and a horse bucks its rider off. Before `entity_tame`. Server-side.
 */
public final class AnimalTame {
    public static final String ID = "animal_tame";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AnimalTameEvent";

    private AnimalTame() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
