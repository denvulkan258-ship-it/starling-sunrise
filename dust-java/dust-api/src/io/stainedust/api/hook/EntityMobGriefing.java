package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * May `entity` change the world? (NeoForge's `EntityMobGriefingEvent`, `EventHooks.canEntityGrief`.) `can_grief` starts as the `mob_griefing` game rule; set it either way. Asked for a mob explosion (`ExplosionInteraction.MOB`, for the creeper, wither, ghast fireball or wither skull), a mob picking up items, an enderman taking or placing a block, a sheep eating grass, a mob trampling farmland or turtle eggs, a ravager breaking leaves or crops, a wither breaking blocks or leaving a wither rose, a silverfish leaving or entering stone, a snow golem's snow, a fox's berries, a rabbit's carrots, a villager's farming, an evoker's sheep, a zombie trampling eggs, an allay's pickup, and a mob's arrow or small fireball changing a block (asked for its owner), a zombie breaking a door, the dragon breaking blocks, a ravager breaking pitcher crops, a burning mob melting powder snow, a weaving mob's cobwebs, and decorations and items in explosions (asked for the exploding entity, and for the mob that causes the blast). Asked often: answer fast. Server-side.
 */
public final class EntityMobGriefing {
    public static final String ID = "entity_mob_griefing";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private EntityMobGriefing() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
