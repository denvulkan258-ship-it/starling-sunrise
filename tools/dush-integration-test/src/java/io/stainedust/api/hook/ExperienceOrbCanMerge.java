package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether the experience orb `into` takes the orb `from` in (vanilla's `ExperienceOrb.canMerge`): the same value, and ids a multiple of 40 apart. Asked for each pair whose boxes meet, when an orb spawns (`tryMergeToExisting`: `from` is 0, the new orb isn't an entity yet, and only `from_value` is known) and every 20 ticks as an orb scans for neighbours (`scanForMerges`). `can_merge` holds vanilla's answer; change it either way. A merged orb counts as `count` orbs of `into`'s value, so forcing orbs of different values together drops points unless the mod raises `into`'s value with `ExperienceOrbRef::set_value` in `experience_orb_merge`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ExperienceOrbCanMerge {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void experienceOrbCanMerge(java.lang.String dimension, java.lang.Integer into, java.lang.Integer from, java.lang.Integer intovalue, java.lang.Integer fromvalue, java.lang.Boolean canmerge, CallbackInfo ci);
}