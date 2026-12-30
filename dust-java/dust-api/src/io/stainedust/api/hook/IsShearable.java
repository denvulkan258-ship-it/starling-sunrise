package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether `entity` can be sheared now with `shears` (NeoForge's `IShearable.isShearable`), asked where a player's shears (`player` is who holds them) or a dispenser's (`player` none) meet it, before the `player_shear_entity` or `block_shear_entity` hook. The first part to answer wins, in dispatch order: `Some(true)` shears it through [`EntityPart::on_sheared`] in place of the species' own shearing, `Some(false)` leaves it unsheared (a player's click then does nothing), and `None` leaves it to the next part and then to the species. `shears` is a read-only view over the resident stack; call `shears.project()` only when components or an owned snapshot are needed. Both sides ask it, as `ShearsItem.interactLivingEntity` does (a client predicting a player's click answers the same question the server does); `host` says which side asks, and a dispenser's ask is the server's alone.
 */
public final class IsShearable {
    public static final String ID = "is_shearable";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:IsShearableEvent";

    private IsShearable() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
