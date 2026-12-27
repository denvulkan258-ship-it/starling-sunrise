package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Declare villager professions once per mod load, before world admission. The engine resolves every reference atomically with the owning resource tables. Vanilla replacement and overlapping custom acquisition POIs are refused. NeoForge adds a profession through `RegisterEvent` on `Registries.VILLAGER_PROFESSION`; this hook declares it as data, so only the registration moment corresponds. If this listener panics or a phase call is refused, none of its registrations take effect.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterVillagerProfessions {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerVillagerProfessions(java.lang.Object professions, CallbackInfo ci);
}