package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * What damage does to a general entity row of type `kind` (`mymod:potato`): vanilla's `Entity.hurtServer(ServerLevel, DamageSource, float)`, which a non-living entity class overrides to say whether the hit counted. Create's potato shots, contraptions and super glue do. Every route that hurts an entity reaches it: `EntityRef::hurt` and `/damage`, a player's attack, a vanilla projectile that hits the row, an explosion in reach, and a burning row's fire damage. One answer per kind, as a Java class has one `hurtServer`. Only the mod that declares the entity type may attach a part that implements this hook; a part another mod, or any mod on a vanilla type, attaches refuses the load. Other mods veto a hit through `entity_invulnerability_check`, which is NeoForge's `EntityInvulnerabilityCheckEvent`. No priority chain exists. The engine's guards run first, in the order of vanilla's `Entity.isInvulnerableToBase`: the row is removed; or it is `Invulnerable` and the source is neither `#bypasses_invulnerability` nor a creative player's; or the source is `#is_fire` and the type is fire immune; or the source is `#is_fall` and the type is in `#fall_damage_immune`. Then `entity_invulnerability_check` is asked, as vanilla's `isInvulnerableTo` does. A refusal by any of them returns false from the hit and never calls the part. `event.accepted` starts `false`: a part that does not set it refuses the hit, as an entity that takes no damage does, and it is the hit's answer (`hurtServer`'s result), so a refused arrow bounces as it does off any entity that refuses. `event.source` is the hit's source: its damage type, the entity ids of its direct and causing entities (0 for none) and its position. Read its tags through `event.subject.host().tags()` (`damage_type_in_tag`, vanilla's `DamageSource.is(TagKey)`). `event.amount` is the damage dealt, never negative or non-finite. The engine adds nothing to an accepted hit: a row has no health, armour or knockback, and no kill credit. The part breaks the row, drops items, plays sounds or sets its own velocity through `event.subject`, an [`EntityServerScope`](mod_api::EntityServerScope) as `general_entity_tick`'s: `with_view` lends the live row and `host()` borrows `&mut dyn ServerHost` sequentially. `event.mark_hurt()` is vanilla's `Entity.markHurt` (the row's velocity is sent to clients) and `event.damage_event()` is `gameEvent(GameEvent.ENTITY_DAMAGE)`, each applied once the part returns. The part runs inside the caller's transaction: a rollback undoes its writes and its answer. A panic in the part refuses the hit. Server-side.
 */
public final class GeneralEntityHurt {
    public static final String ID = "general_entity_hurt";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 1;
    public static final String OWNER_TRAIT = "EntityPart";
    public static final String EVENT = "event:GeneralEntityHurtEvent";

    private GeneralEntityHurt() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
