package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player right-clicks the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:cow`) with `hand` (`Hand::Main` or `Hand::Off`), holding `stack` (none in an empty hand): where `Player.interactOn` starts, before the entity's own `interact` and the item's `interactLivingEntity`. Both logical sides answer independently, once per hand, main hand before off hand. A consuming client result ends the loop; only Success swings there. SuccessServer and Consume consume without a client swing. Fail, Pass and TryWithEmptyHand fall through on this entity path. A server-only answer leaves the client's off-hand prediction unchanged. ClientHost permits reads and local effects, not authoritative writes. A client without this mod predicts vanilla here; the server corrects it.
 */
public final class EntityInteract {
    public static final String ID = "entity_interact";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:EntityInteractEvent";

    private EntityInteract() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
