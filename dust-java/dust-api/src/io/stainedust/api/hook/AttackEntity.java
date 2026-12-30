package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player attacks the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:item_frame`, `minecraft:cow`, `minecraft:player`) standing at `pos`: `ServerGamePacketListenerImpl.handleInteract`'s attack, once in reach, where `Player.attack` starts. The swing has not begun, so the attacking player's attack strength is still the charge the blow uses (vanilla reads it at the start of `Player.attack`; the swing resets it afterwards). Set `canceled` and the blow does nothing (no damage, no knockback, the frame keeps its item). Server-side, for every player of the world (`host.players().acting_player()` says who).
 */
public final class AttackEntity {
    public static final String ID = "attack_entity";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AttackEntityEvent";

    private AttackEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
