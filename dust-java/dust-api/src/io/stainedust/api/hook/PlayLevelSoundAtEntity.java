package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A sound bound to `entity` is about to play (NeoForge's `PlayLevelSoundEvent.AtEntity`, in `Level.playSeededSound`'s entity overload, `playSound(except, sourceEntity, ...)`): a goat horn, a frog's tongue, eating and spawn, an animal eating (frog, goat, sniffer), a long jump, a goat's ram, a breeze's charge and deflection, shearing (sheep, mooshroom, snow golem, bogged, copper golem), dye on a sheep, an axe on a copper golem, an allay's item and duplication, a ghastling hatching, a trident thrown (the trident) or riptide (the player), and a mod's sound bound to an entity. Queued server sounds are asked as they go out. For a transactional server request, the hook runs synchronously at the call; only the resolved effect is deferred. Sounds emitted by a level-sound listener are not re-dispatched to level-sound listeners. The fields and their rules are `play_level_sound_at_position`'s. Client entity-sound packets ask before playback and keep following their emitter; an absent emitter plays nothing. `LocalPlayer.playSound` also asks this hook, including steps, falls, hurt, bundle clicks and consumption; these remain positional sounds, not following sounds. Both sides, distinguished by `HostSide`.
 */
public final class PlayLevelSoundAtEntity {
    public static final String ID = "play_level_sound_at_entity";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayLevelSoundAtEntityEvent";

    private PlayLevelSoundAtEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
