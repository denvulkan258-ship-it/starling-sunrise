package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The player `tamer` (UUID) and `tamer_entity_id` is about to tame the mob `entity` of `kind` (`AnimalTameEvent`): its taming roll succeeded (a wolf's bone, a cat's fish, a parrot's seeds or a nautilus's food; a horse, donkey, mule or llama the player rides). Set `cancel` for the attempt to fail instead, as a failed roll does: smoke for a pet, and a horse bucks its rider off. Before `entity_tame`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface AnimalTame {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void animalTame(java.math.BigInteger tamer, java.lang.Integer tamerentityid, java.lang.Integer entity, java.lang.String kind, java.lang.Boolean cancel, CallbackInfo ci);
}