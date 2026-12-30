package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Declare villager professions once per mod load, before world admission. The engine resolves every reference atomically with the owning resource tables. Vanilla replacement and overlapping custom acquisition POIs are refused. NeoForge adds a profession through `RegisterEvent` on `Registries.VILLAGER_PROFESSION`; this hook declares it as data, so only the registration moment corresponds. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
public final class RegisterVillagerProfessions {
    public static final String ID = "register_villager_professions";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterVillagerProfessionsEvent";

    private RegisterVillagerProfessions() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
