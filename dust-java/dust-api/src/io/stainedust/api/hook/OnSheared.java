package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Shears `entity` (NeoForge's `IShearable.onSheared`): called on the part whose [`EntityPart::is_shearable`] said `Some(true)`, once the shear hooks let it through. Change the entity and play its sound here, and append drops to `event.drops`: the game spawns each as `IShearable.spawnShearedDrop` does (a snow golem's at its eye height, a bogged's and a mooshroom's at the top of its box, a mooshroom's with no pickup delay, any other one block above its feet with a small random push drawn only once the item joined), posts the shear game event and damages the shears. `shears` is a read-only view over the resident stack; call `shears.project()` only when components or an owned snapshot are needed. Both sides run it (`ShearsItem.interactLivingEntity` calls `onSheared` on both): a client predicting the click changes its copy of the entity and plays its sound, and the `drops` it fills are discarded there, since only the server spawns drops, damages the shears and shears for a dispenser (`host` says which side runs).
 */
public final class OnSheared {
    public static final String ID = "on_sheared";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "EntityPart";
    public static final String EVENT = "event:OnShearedEvent";

    private OnSheared() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
