package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * How visible `entity` is to `looking` (NeoForge's `LivingVisibilityEvent`, last in `LivingEntity.getVisibilityPercent`): the range a mob's targeting check sees it from is scaled by `visibility`. It comes in as vanilla's percent (sneaking 0.8, invisibility by armour cover, a worn head's `mob_visibility`: 0.5 to its own mob type); multiply it to scale. Values below 0 count as 0, and the result is clamped to 10. Asked for any living target, by the mobs whose targeting checks scale by visibility (hostile targeting, sensors, the happy ghast's tempt). A mob target comes in without the sneaking factor, which vanilla reads through `isDiscrete`. Server-side.
 */
public final class LivingVisibility {
    public static final String ID = "living_visibility";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private LivingVisibility() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
