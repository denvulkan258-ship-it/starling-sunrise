package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `LivingUseTotemEvent` at `LivingEntity.checkTotemDeathProtection`. Fires for each eligible hand's actual `death_protection` stack in main-hand, then off-hand order, until a candidate is accepted. Cancel to leave that stack alone and try the next hand. Damage that bypasses invulnerability never checks either hand. Accepted protection resolves before damage Post.
 */
public final class LivingUseTotem {
    public static final String ID = "living_use_totem";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingUseTotemEvent";

    private LivingUseTotem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
