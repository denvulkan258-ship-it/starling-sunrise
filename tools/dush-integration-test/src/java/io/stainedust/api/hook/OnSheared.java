package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Shears `entity` (NeoForge's `IShearable.onSheared`): called on the part whose [`EntityPart::is_shearable`] said `Some(true)`, once the shear hooks let it through. Change the entity and play its sound here, and append drops to `event.drops`: the game spawns each as `IShearable.spawnShearedDrop` does (a snow golem's at its eye height, a bogged's and a mooshroom's at the top of its box, a mooshroom's with no pickup delay, any other one block above its feet with a small random push drawn only once the item joined), posts the shear game event and damages the shears. `shears` is a read-only view over the resident stack; call `shears.project()` only when components or an owned snapshot are needed. Both sides run it (`ShearsItem.interactLivingEntity` calls `onSheared` on both): a client predicting the click changes its copy of the entity and plays its sound, and the `drops` it fills are discarded there, since only the server spawns drops, damages the shears and shears for a dispenser (`host` says which side runs).
 */
@SideAnnotation(Side.BOTH)
public interface OnSheared {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void onSheared(java.lang.Object entity, java.util.Optional<java.lang.Object> player, java.lang.Object shears, java.util.List<java.lang.Object> drops, CallbackInfo ci);
}