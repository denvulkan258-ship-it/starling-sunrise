package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * a right-click on an entity with the point clicked: `entity_interact_specific` hears the entity, its type, the held stack and the point clicked, measured from the entity's position, before `native_interact_entity` (NeoForge's `PlayerInteractEvent.EntityInteractSpecific` counterpart); a claim swings the hand and ends the click. Server-side. Bundles need "hooks": @API:entity_interact_specific@.
 */
@SideAnnotation(Side.SERVER)
public interface EntityInteractSpecific {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void entityInteractSpecific(java.lang.Integer entity, java.lang.String kind, java.util.Optional<java.lang.Object> stack, java.lang.Object location, java.lang.Boolean claimed, CallbackInfo ci);
}