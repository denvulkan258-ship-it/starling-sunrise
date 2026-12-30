package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `entity` moved from the 16x16x16 section `old_section` into `new_section` (NeoForge's `EntityEvent.EnteringSection`, vanilla's `EntitySectionStorage` callbacks on `Entity.setPosRaw`). Both are section coordinates (`SectionPos`: each block coordinate shifted right by 4), and `chunk_changed` is NeoForge's `didChunkChange`: the x or z section differs, so the entity is in another chunk column. `host` is the side that saw the move. Nothing can be cancelled: the entity is already in its new section. Told on each side synchronously after the position write and section filing, once for every section change, from the section the entity was in before that move: two moves told apart are two events, and a move out and one back are two. The moves: an entity's own move in its tick (on the server every kind in the level's lists, the fishing hooks and the dragon; on a client each entity it shows, where its interpolation puts it), each move a server player sent, a teleport (`/tp`, a mod's `teleport_to`), a piston or shulker push, and on a client each packet that places an entity (its own player's teleport, a vehicle it drives). A mob's teleport in its own tick (an enderman's, a pet's to its owner, a shulker's) is a move of its own, before the walk that follows it, each one when it teleports twice; one collision-resolved walk is one move. An entity joining a level, changing level, or a player respawning starts in its section untold, as vanilla adds it to its section without this event; one that moves before its first tick is told. A listener must defer moving or removing the entity until the write completes, because the write is still in progress while this hook runs. Which Host a listener gets decides what it can read. A write told while the mob view is borrowed (the write happened inside that mob's own tick) gets a position-only Host: the crossing entity's position, and `entity_residency` answers `EntityResidency::Busy` for it (its row is lent to the tick) and `Gone` for every other entity; a player move also answers that player's ground flag and velocity before the move updates them, and `local_player` on the client. Every other Host operation is refused with its typed refusal while a view is borrowed. A write told with the owning Host (including a mob write delivered after its row is restored) can read the resident entities. Crossings queued while a listener runs, for example by a vehicle teleport, are told after that callback returns, in the order they were filed, with the owning Host before the pass resumes. Each keeps the placement of the move that filed it: a later move, or the entity's removal, neither rewrites nor deletes it, and a read of that entity's position while it is told answers that placement (the no-reentry rule rules out telling it at its own write).
 */
public final class EntityEnteringSection {
    public static final String ID = "entity_entering_section";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private EntityEnteringSection() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
