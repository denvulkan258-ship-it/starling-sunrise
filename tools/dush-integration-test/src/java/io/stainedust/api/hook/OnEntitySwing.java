package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IItemExtension.onEntitySwing`: the player in place (`entity`, its `Entity.getId` when known) is about to swing `stack` in `hand`: where `LivingEntity.swing` starts, for an attack, a use or a swing the server asked for. Set `canceled` and no swing starts: no animation and no swing packet. Only the `ItemPart`s attached to `stack`'s item are asked. Both sides, as vanilla's: answer the same on both, and change the world only where this `Game` runs the world, not on a server's client. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
@SideAnnotation(Side.BOTH)
public interface OnEntitySwing {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void onEntitySwing(java.lang.Object stack, java.util.Optional<java.lang.Integer> entity, java.lang.Object hand, java.lang.Boolean canceled, CallbackInfo ci);
}