package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player right-clicks the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:cow`) with `hand` (`Hand::Main` or `Hand::Off`), holding `stack` (none in an empty hand): where `Player.interactOn` starts, before the entity's own `interact` and the item's `interactLivingEntity`. Both logical sides answer independently, once per hand, main hand before off hand. A consuming client result ends the loop; only Success swings there. SuccessServer and Consume consume without a client swing. Fail, Pass and TryWithEmptyHand fall through on this entity path. A server-only answer leaves the client's off-hand prediction unchanged. ClientHost permits reads and local effects, not authoritative writes. A client without this mod predicts vanilla here; the server corrects it.
 */
@SideAnnotation(Side.BOTH)
public interface EntityInteract {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void entityInteract(java.lang.Object hand, java.lang.Integer entity, java.lang.String kind, java.util.Optional<java.lang.Object> stack, java.util.Optional<java.lang.Object> result, CallbackInfo ci);
}