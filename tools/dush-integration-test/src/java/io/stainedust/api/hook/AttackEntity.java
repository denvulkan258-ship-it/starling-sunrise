package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player attacks the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:item_frame`, `minecraft:cow`, `minecraft:player`) standing at `pos`: `ServerGamePacketListenerImpl.handleInteract`'s attack, once in reach, where `Player.attack` starts. The swing has not begun, so the attacking player's attack strength is still the charge the blow uses (vanilla reads it at the start of `Player.attack`; the swing resets it afterwards). Set `canceled` and the blow does nothing (no damage, no knockback, the frame keeps its item). Server-side, for every player of the world (`host.players().acting_player()` says who).
 */
@SideAnnotation(Side.SERVER)
public interface AttackEntity {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void attackEntity(java.lang.Integer entity, java.lang.String kind, java.lang.Object pos, java.lang.Boolean canceled, CallbackInfo ci);
}