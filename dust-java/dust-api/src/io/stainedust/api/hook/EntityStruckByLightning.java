package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A lightning bolt is about to hit `entity` (NeoForge's `EntityStruckByLightningEvent`, before `Entity.thunderHit`): once per bolt strike for each entity whose box meets the strike box (3 blocks around, 9 up), players included. `bolt` is the lightning bolt. Set `cancel` to spare the entity: no fire or damage, and no conversion (pig, villager, mooshroom, creeper, copper golem). It still counts as struck for Channeling's advancement. Not asked for a visual-only bolt, which hits nothing. Server-side.
 */
public final class EntityStruckByLightning {
    public static final String ID = "entity_struck_by_lightning";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private EntityStruckByLightning() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
